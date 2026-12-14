package sn.isep.dao;
import sn.isep.modele.Offre;
import java.sql.SQLException;
import java.util.List;
public interface OffreDao { List<Offre> rechercher(String motCle) throws SQLException; }
