
package sn.isep.dao;

import sn.isep.modele.Offre;
import sn.isep.modele.CritereRecherche;
import sn.isep.util.Database;

import java.sql.*;
import java.util.*;

public class OffreDaoJdbc implements OffreDao {

    @Override
    public List<Offre> rechercher(String motCle) throws SQLException {
        CritereRecherche criteres = new CritereRecherche(
            motCle, null, null, null, null, false
        );
        return rechercher(criteres);
    }

    @Override
    public List<Offre> rechercher(CritereRecherche criteres)
            throws SQLException {

        List<Offre> out = new ArrayList<>();
        List<Object> parametres = new ArrayList<>();

        StringBuilder sql = new StringBuilder(
            "SELECT o.id, p.nom, b.nom AS vendeur, o.prix, " +
            "(o.stock_physique-o.stock_reserve) AS disponible, o.etat " +
            "FROM offre o " +
            "JOIN produit p ON p.id=o.produit_id " +
            "JOIN boutique b ON b.id=o.boutique_id " +
            "WHERE o.active=1 AND b.statut='VALIDEE' "
        );

        if (criteres != null) {

            if (criteres.getMotCle() != null &&
                    !criteres.getMotCle().isBlank()) {
                sql.append("AND (p.nom LIKE ? OR p.description LIKE ?) ");
                String q = "%" + criteres.getMotCle().trim() + "%";
                parametres.add(q);
                parametres.add(q);
            }

            if (criteres.getCategorie() != null) {
                sql.append("AND p.categorie_id=? ");
                parametres.add(criteres.getCategorie().getId());
            }

            if (criteres.getPrixMinimum() != null) {
                sql.append("AND o.prix >= ? ");
                parametres.add(criteres.getPrixMinimum());
            }

            if (criteres.getPrixMaximum() != null) {
                sql.append("AND o.prix <= ? ");
                parametres.add(criteres.getPrixMaximum());
            }

            if (criteres.getVendeur() != null) {
                sql.append("AND b.vendeur_id=? ");
                parametres.add(criteres.getVendeur().getId());
            }

            if (criteres.isDisponibleUniquement()) {
                sql.append("AND o.stock_physique > o.stock_reserve ");
            }
        }

        sql.append("ORDER BY p.nom LIMIT 50");

        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(sql.toString())) {

            for (int i = 0; i < parametres.size(); i++) {
                ps.setObject(i + 1, parametres.get(i));
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    out.add(new Offre(
                        rs.getLong("id"),
                        rs.getString("nom"),
                        rs.getString("vendeur"),
                        rs.getBigDecimal("prix"),
                        rs.getInt("disponible"),
                        rs.getString("etat")
                    ));
                }
            }
        }

        return out;
    }
}
