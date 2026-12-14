
package sn.isep.dao;

import sn.isep.modele.Boutique;
import sn.isep.modele.StatutBoutique;
import sn.isep.modele.Vendeur;
import sn.isep.util.Database;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class BoutiqueDaoJdbc implements BoutiqueDao {

    private Boutique convertir(ResultSet rs) throws SQLException {
        Vendeur vendeur = new Vendeur(
                rs.getInt("vendeur_id"),
                rs.getString("vendeur_nom"),
                rs.getString("vendeur_email"),
                rs.getString("vendeur_telephone")
        );

        return new Boutique(
                rs.getInt("id"),
                rs.getString("nom"),
                rs.getString("description"),
                vendeur,
                StatutBoutique.valueOf(rs.getString("statut"))
        );
    }

    private String requeteBase() {
        return """
                SELECT b.id, b.nom, b.description, b.statut,
                       u.id AS vendeur_id,
                       u.nom AS vendeur_nom,
                       u.email AS vendeur_email,
                       u.telephone AS vendeur_telephone
                FROM boutique b
                JOIN utilisateur u ON u.id = b.vendeur_id
                """;
    }

    @Override
    public long enregistrer(Boutique boutique) throws SQLException {
        String sql = """
                INSERT INTO boutique (vendeur_id, nom, description, statut)
                VALUES (?, ?, ?, ?)
                """;

        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, boutique.getVendeur().getId());
            ps.setString(2, boutique.getNom());
            ps.setString(3, boutique.getDescription());
            ps.setString(4, boutique.getStatut().name());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }
            }
        }

        throw new SQLException("Impossible de récupérer l'identifiant de la boutique.");
    }

    @Override
    public Optional<Boutique> trouverParId(long id) throws SQLException {
        String sql = requeteBase() + " WHERE b.id = ?";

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

    @Override
    public Optional<Boutique> trouverParVendeur(long vendeurId) throws SQLException {
        String sql = requeteBase() + " WHERE b.vendeur_id = ?";

        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setLong(1, vendeurId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(convertir(rs));
                }
            }
        }

        return Optional.empty();
    }

    @Override
    public List<Boutique> rechercherToutes() throws SQLException {
        List<Boutique> boutiques = new ArrayList<>();
        String sql = requeteBase() + " ORDER BY b.id DESC";

        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                boutiques.add(convertir(rs));
            }
        }

        return boutiques;
    }

    @Override
    public void modifierStatut(long id, StatutBoutique statut) throws SQLException {
        if (statut == null) {
            throw new IllegalArgumentException("Le statut est obligatoire.");
        }

        String sql = "UPDATE boutique SET statut = ? WHERE id = ?";

        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, statut.name());
            ps.setLong(2, id);

            if (ps.executeUpdate() != 1) {
                throw new SQLException("Boutique introuvable.");
            }
        }
    }
}
