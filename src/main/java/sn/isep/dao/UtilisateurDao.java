package sn.isep.dao;

import sn.isep.modele.Utilisateur;
import java.sql.SQLException;
import java.util.Optional;

public interface UtilisateurDao {
    Optional<Utilisateur> authentifier(String email, char[] motDePasse)
            throws SQLException;
}
