
package sn.isep.dao;

import sn.isep.modele.DemandeBoutique;
import sn.isep.modele.StatutDemandeBoutique;
import sn.isep.util.Database;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class DemandeBoutiqueDaoJdbc implements DemandeBoutiqueDao {

    private DemandeBoutique convertir(ResultSet rs) throws SQLException {
        Timestamp date = rs.getTimestamp("date_demande");

        return new DemandeBoutique(
                rs.getLong("id"),
                rs.getLong("vendeur_id"),
                rs.getString("nom"),
                rs.getString("description"),
                rs.getString("coordonnees_reversement"),
                StatutDemandeBoutique.valueOf(rs.getString("statut")),
                date == null ? null : date.toLocalDateTime()
        );
    }

    @Override
    public long enregistrer(DemandeBoutique demande) throws SQLException {
        String sql = """
                INSERT INTO demande_boutique
                (vendeur_id, nom, description, coordonnees_reversement, statut)
                VALUES (?, ?, ?, ?, 'EN_ATTENTE')
                """;

        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setLong(1, demande.vendeurId());
            ps.setString(2, demande.nom());
            ps.setString(3, demande.description());
            ps.setString(4, demande.coordonneesReversement());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }
            }
        }

        throw new SQLException("Impossible de récupérer l'identifiant de la demande.");
    }

    @Override
    public List<DemandeBoutique> rechercherParVendeur(long vendeurId)
            throws SQLException {

        List<DemandeBoutique> demandes = new ArrayList<>();

        String sql = """
                SELECT * FROM demande_boutique
                WHERE vendeur_id = ?
                ORDER BY date_demande DESC
                """;

        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setLong(1, vendeurId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    demandes.add(convertir(rs));
                }
            }
        }

        return demandes;
    }

    @Override
    public List<DemandeBoutique> rechercherEnAttente() throws SQLException {
        List<DemandeBoutique> demandes = new ArrayList<>();

        String sql = """
                SELECT * FROM demande_boutique
                WHERE statut = 'EN_ATTENTE'
                ORDER BY date_demande ASC
                """;

        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                demandes.add(convertir(rs));
            }
        }

        return demandes;
    }

    @Override
    public void modifierStatut(long id, StatutDemandeBoutique statut)
            throws SQLException {

        String sql = """
                UPDATE demande_boutique
                SET statut = ?
                WHERE id = ? AND statut = 'EN_ATTENTE'
                """;

        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, statut.name());
            ps.setLong(2, id);

            if (ps.executeUpdate() != 1) {
                throw new SQLException(
                        "Demande introuvable ou déjà traitée."
                );
            }
        }
    }

    @Override
    public Optional<DemandeBoutique> trouverParId(long id)
            throws SQLException {

        String sql = "SELECT * FROM demande_boutique WHERE id = ?";

        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setLong(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(convertir(rs));
                }
            }
        }

        return Optional.empty();
    }
}
