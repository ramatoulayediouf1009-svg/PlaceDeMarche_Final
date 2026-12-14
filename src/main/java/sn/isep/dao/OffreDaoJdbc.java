package sn.isep.dao;
import sn.isep.modele.Offre;
import sn.isep.util.Database;
import java.sql.*;
import java.util.*;
public class OffreDaoJdbc implements OffreDao {
 public List<Offre> rechercher(String motCle) throws SQLException {
  List<Offre> out=new ArrayList<>();
  String sql="SELECT o.id,p.nom,b.nom AS vendeur,o.prix,(o.stock_physique-o.stock_reserve) AS disponible,o.etat FROM offre o JOIN produit p ON p.id=o.produit_id JOIN boutique b ON b.id=o.boutique_id WHERE o.active=1 AND b.statut='VALIDEE' AND (p.nom LIKE ? OR p.description LIKE ?) ORDER BY p.nom LIMIT 50";
  try(Connection c=Database.getConnection(); PreparedStatement ps=c.prepareStatement(sql)){
   String q="%"+(motCle==null?"":motCle.trim())+"%"; ps.setString(1,q); ps.setString(2,q);
   try(ResultSet rs=ps.executeQuery()){while(rs.next())out.add(new Offre(rs.getLong("id"),rs.getString("nom"),rs.getString("vendeur"),rs.getBigDecimal("prix"),rs.getInt("disponible"),rs.getString("etat")));}
  } return out;
 }
}
