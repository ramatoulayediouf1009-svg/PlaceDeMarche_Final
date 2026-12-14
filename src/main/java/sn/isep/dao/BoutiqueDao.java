
package sn.isep.dao;

import sn.isep.modele.Boutique;
import sn.isep.modele.StatutBoutique;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface BoutiqueDao {

    long enregistrer(Boutique boutique) throws SQLException;

    Optional<Boutique> trouverParId(long id) throws SQLException;

    Optional<Boutique> trouverParVendeur(long vendeurId) throws SQLException;

    List<Boutique> rechercherToutes() throws SQLException;

    void modifierStatut(long id, StatutBoutique statut) throws SQLException;
}
