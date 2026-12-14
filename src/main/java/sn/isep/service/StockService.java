package sn.isep.service;
import java.sql.*;
public class StockService {
 public void reserver(long offreId,int quantite) throws SQLException {
  if(quantite<1) throw new IllegalArgumentException("La quantité doit être positive");
  String sql="UPDATE offre SET stock_reserve=stock_reserve+?, version=version+1 WHERE id=? AND active=1 AND stock_physique-stock_reserve>=?";
  try(Connection c=sn.isep.util.Database.getConnection(); PreparedStatement ps=c.prepareStatement(sql)){
   ps.setInt(1,quantite); ps.setLong(2,offreId); ps.setInt(3,quantite);
   if(ps.executeUpdate()!=1) throw new SQLException("Stock insuffisant ou offre indisponible");
  }
 }
 public void liberer(long offreId,int quantite) throws SQLException {
  String sql="UPDATE offre SET stock_reserve=GREATEST(0,stock_reserve-?),version=version+1 WHERE id=?";
  try(Connection c=sn.isep.util.Database.getConnection(); PreparedStatement ps=c.prepareStatement(sql)){ps.setInt(1,quantite);ps.setLong(2,offreId);ps.executeUpdate();}
 }
}
