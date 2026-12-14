package sn.isep.dao;

import sn.isep.modele.*;
import sn.isep.util.Database;
import sn.isep.util.PasswordHasher;

import java.sql.*;
import java.util.Optional;

public class UtilisateurDaoJdbc implements UtilisateurDao {

    @Override
    public Optional<Utilisateur> authentifier(
            String email, char[] motDePasse) throws SQLException {

        String sql = "SELECT id, nom, email, role, mot_de_passe_hash " +
                     "FROM utilisateur WHERE email=? AND actif=1";

        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String hashEnregistre =
                            rs.getString("mot_de_passe_hash");

                    if (PasswordHasher.verify(motDePasse, hashEnregistre)) {
                        return Optional.of(
                            new Utilisateur(
                                rs.getLong("id"),
                                rs.getString("nom"),
                                rs.getString("email"),
                                Role.valueOf(rs.getString("role"))
                            )
                        );
                    }
                }
            }
        }

        return Optional.empty();
    }
}
