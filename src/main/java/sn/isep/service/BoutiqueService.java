
package sn.isep.service;

import sn.isep.dao.DemandeBoutiqueDao;
import sn.isep.dao.DemandeBoutiqueDaoJdbc;
import sn.isep.modele.DemandeBoutique;
import sn.isep.modele.Role;
import sn.isep.modele.StatutBoutique;
import sn.isep.modele.StatutDemandeBoutique;
import sn.isep.modele.Utilisateur;
import sn.isep.util.Database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.util.List;

public class BoutiqueService {

    private final DemandeBoutiqueDao demandeDao;

    public BoutiqueService() {
        this(new DemandeBoutiqueDaoJdbc());
    }

    public BoutiqueService(DemandeBoutiqueDao demandeDao) {
        this.demandeDao = demandeDao;
    }

    private void verifierAdmin(Utilisateur utilisateur) {
        if (utilisateur == null || utilisateur.role() != Role.ADMIN) {
            throw new SecurityException(
                    "Cette action est réservée à l'administrateur."
            );
        }
    }

    // EF-02 : un utilisateur connecté demande l'ouverture d'une boutique.
    public long demanderOuverture(
            Utilisateur utilisateur,
            String nom,
            String description,
            String coordonneesReversement
    ) throws SQLException {

        if (utilisateur == null || utilisateur.role() == Role.ADMIN) {
            throw new SecurityException(
                    "Un compte client ou vendeur connecté est nécessaire."
            );
        }

        if (nom == null || nom.isBlank()) {
            throw new IllegalArgumentException("Le nom de la boutique est obligatoire.");
        }

        if (coordonneesReversement == null
                || coordonneesReversement.isBlank()) {
            throw new IllegalArgumentException(
                    "Les coordonnées de reversement sont obligatoires."
            );
        }

        DemandeBoutique demande = new DemandeBoutique(
                0,
                utilisateur.id(),
                nom.trim(),
                description,
                coordonneesReversement.trim(),
                StatutDemandeBoutique.EN_ATTENTE,
                LocalDateTime.now()
        );

        return demandeDao.enregistrer(demande);
    }

    // Consultation des demandes par leur propriétaire.
    public List<DemandeBoutique> mesDemandes(Utilisateur utilisateur)
            throws SQLException {

        if (utilisateur == null) {
            throw new SecurityException("Connexion obligatoire.");
        }

        return demandeDao.rechercherParVendeur(utilisateur.id());
    }

    // Consultation des demandes en attente par l'administrateur.
    public List<DemandeBoutique> demandesEnAttente(Utilisateur admin)
            throws SQLException {

        verifierAdmin(admin);
        return demandeDao.rechercherEnAttente();
    }

    // EF-03 : validation atomique d'une demande.
    public long validerDemande(Utilisateur admin, long demandeId)
            throws SQLException {

        verifierAdmin(admin);

        try (Connection c = Database.getConnection()) {
            c.setAutoCommit(false);

            try {
                long vendeurId;
                String nom;
                String description;

                String recherche = """
                        SELECT vendeur_id, nom, description
                        FROM demande_boutique
                        WHERE id = ? AND statut = 'EN_ATTENTE'
                        FOR UPDATE
                        """;

                try (PreparedStatement ps = c.prepareStatement(recherche)) {
                    ps.setLong(1, demandeId);

                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) {
                            throw new SQLException(
                                    "Demande introuvable ou déjà traitée."
                            );
                        }

                        vendeurId = rs.getLong("vendeur_id");
                        nom = rs.getString("nom");
                        description = rs.getString("description");
                    }
                }

                String validation = """
                        UPDATE demande_boutique
                        SET statut = 'VALIDEE'
                        WHERE id = ? AND statut = 'EN_ATTENTE'
                        """;

                try (PreparedStatement ps = c.prepareStatement(validation)) {
                    ps.setLong(1, demandeId);

                    if (ps.executeUpdate() != 1) {
                        throw new SQLException("Impossible de valider la demande.");
                    }
                }

                String creation = """
                        INSERT INTO boutique
                        (vendeur_id, nom, description, statut)
                        VALUES (?, ?, ?, 'VALIDEE')
                        """;

                long boutiqueId;

                try (PreparedStatement ps = c.prepareStatement(
                        creation, Statement.RETURN_GENERATED_KEYS)) {

                    ps.setLong(1, vendeurId);
                    ps.setString(2, nom);
                    ps.setString(3, description);
                    ps.executeUpdate();

                    try (ResultSet rs = ps.getGeneratedKeys()) {
                        if (!rs.next()) {
                            throw new SQLException(
                                    "Impossible de créer la boutique."
                            );
                        }

                        boutiqueId = rs.getLong(1);
                    }
                }

                String changementRole = """
                        UPDATE utilisateur
                        SET role = 'VENDEUR'
                        WHERE id = ?
                        """;

                try (PreparedStatement ps = c.prepareStatement(changementRole)) {
                    ps.setLong(1, vendeurId);

                    if (ps.executeUpdate() != 1) {
                        throw new SQLException("Utilisateur introuvable.");
                    }
                }

                c.commit();
                return boutiqueId;

            } catch (SQLException | RuntimeException e) {
                c.rollback();
                throw e;
            }
        }
    }

    // Refus d'une demande par l'administrateur.
    public void refuserDemande(Utilisateur admin, long demandeId)
            throws SQLException {

        verifierAdmin(admin);

        String sql = """
                UPDATE demande_boutique
                SET statut = 'REFUSEE'
                WHERE id = ? AND statut = 'EN_ATTENTE'
                """;

        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setLong(1, demandeId);

            if (ps.executeUpdate() != 1) {
                throw new SQLException(
                        "Demande introuvable ou déjà traitée."
                );
            }
        }
    }

    // Suspension ou réactivation d'une boutique par l'administrateur.
    public void modifierStatutBoutique(
            Utilisateur admin,
            long boutiqueId,
            StatutBoutique statut
    ) throws SQLException {

        verifierAdmin(admin);

        if (statut != StatutBoutique.SUSPENDUE
                && statut != StatutBoutique.VALIDEE) {
            throw new IllegalArgumentException(
                    "Statut de modification non autorisé."
            );
        }

        String sql = """
                UPDATE boutique
                SET statut = ?
                WHERE id = ?
                """;

        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, statut.name());
            ps.setLong(2, boutiqueId);

            if (ps.executeUpdate() != 1) {
                throw new SQLException("Boutique introuvable.");
            }
        }
    }
}
