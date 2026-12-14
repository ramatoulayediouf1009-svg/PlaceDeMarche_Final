
package sn.isep.dao;

import sn.isep.modele.Offre;
import sn.isep.modele.CritereRecherche;

import java.sql.SQLException;
import java.util.List;

public interface OffreDao {

    List<Offre> rechercher(String motCle) throws SQLException;

    default List<Offre> rechercher(CritereRecherche criteres) throws SQLException {
        return rechercher(criteres.getMotCle());
    }
}
