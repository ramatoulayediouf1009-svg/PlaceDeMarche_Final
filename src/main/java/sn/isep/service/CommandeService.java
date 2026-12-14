package sn.isep.service;
import java.math.*;
import java.sql.*;
import java.util.*;
import sn.isep.util.Database;
public class CommandeService {
 private final PaiementGateway paiement;
 public CommandeService(PaiementGateway paiement){this.paiement=paiement;}
 // Validation du panier et création des sous-commandes par vendeur dans une transaction unique.
 public long commander(long clientId,Map<Long,Integer> panier) throws SQLException {
  if(panier==null||panier.isEmpty()) throw new IllegalArgumentException("Le panier est vide");
  try(Connection c=Database.getConnection()){
   c.setAutoCommit(false);
   try {
    long commandeId;
    try(PreparedStatement p=c.prepareStatement("INSERT INTO commande(client_id,total) VALUES(?,0)",Statement.RETURN_GENERATED_KEYS)){
     p.setLong(1,clientId);p.executeUpdate();try(ResultSet k=p.getGeneratedKeys()){k.next();commandeId=k.getLong(1);}
    }
    BigDecimal total=BigDecimal.ZERO;
    Map<Long,Long> sous=new HashMap<>();
    for(var item:panier.entrySet()){
     long offreId=item.getKey(); int qty=item.getValue();
     if(offreId<=0 || qty<1) throw new IllegalArgumentException("Offre et quantité doivent être valides");
     String q="SELECT o.prix,o.stock_physique,o.stock_reserve,p.nom,b.id boutique_id,COALESCE(b.taux_commission,cat.taux_commission,0.10) taux FROM offre o JOIN produit p ON p.id=o.produit_id JOIN boutique b ON b.id=o.boutique_id LEFT JOIN categorie cat ON cat.id=p.categorie_id WHERE o.id=? AND o.active=1 AND b.statut='VALIDEE' FOR UPDATE";
     BigDecimal prix,taux;String nom;long boutique;
     try(PreparedStatement p=c.prepareStatement(q)){p.setLong(1,offreId);try(ResultSet r=p.executeQuery()){if(!r.next())throw new SQLException("Offre introuvable");prix=r.getBigDecimal("prix");nom=r.getString("nom");boutique=r.getLong("boutique_id");taux=r.getBigDecimal("taux");if(r.getInt("stock_physique")-r.getInt("stock_reserve")<qty)throw new SQLException("Stock insuffisant: "+nom);}}
     long sc;
     if(!sous.containsKey(boutique)){
      try(PreparedStatement p=c.prepareStatement("INSERT INTO sous_commande(commande_id,boutique_id) VALUES(?,?)",Statement.RETURN_GENERATED_KEYS)){p.setLong(1,commandeId);p.setLong(2,boutique);p.executeUpdate();try(ResultSet k=p.getGeneratedKeys()){k.next();sc=k.getLong(1);}}
      sous.put(boutique,sc);
     } else sc=sous.get(boutique);
     BigDecimal st=prix.multiply(BigDecimal.valueOf(qty)); BigDecimal com=st.multiply(taux).setScale(2,RoundingMode.HALF_UP);
     try(PreparedStatement p=c.prepareStatement("INSERT INTO ligne_commande(sous_commande_id,offre_id,nom_produit_snapshot,prix_unitaire,quantite,taux_commission,commission,net_vendeur) VALUES(?,?,?,?,?,?,?,?)")){
      p.setLong(1,sc);p.setLong(2,offreId);p.setString(3,nom);p.setBigDecimal(4,prix);p.setInt(5,qty);p.setBigDecimal(6,taux);p.setBigDecimal(7,com);p.setBigDecimal(8,st.subtract(com));p.executeUpdate();
     }
     try(PreparedStatement p=c.prepareStatement("UPDATE offre SET stock_reserve=stock_reserve+?,version=version+1 WHERE id=? AND stock_physique-stock_reserve>=?")){p.setInt(1,qty);p.setLong(2,offreId);p.setInt(3,qty);if(p.executeUpdate()!=1)throw new SQLException("Conflit de stock");}
     total=total.add(st);
    }
    try(PreparedStatement p=c.prepareStatement("UPDATE commande SET total=? WHERE id=?")){p.setBigDecimal(1,total);p.setLong(2,commandeId);p.executeUpdate();}
    c.commit(); return commandeId;
   } catch(Exception e){c.rollback();if(e instanceof SQLException se)throw se;throw new SQLException(e);}
  }
 }
 public PaiementGateway.ResultatPaiement payer(long commandeId,BigDecimal montant) throws SQLException {
  var result=paiement.payer(montant,"CMD-"+commandeId);
  if(!result.accepte()) return result;
  try(Connection c=Database.getConnection()){
   c.setAutoCommit(false);
   try{
    try(PreparedStatement p=c.prepareStatement("INSERT INTO paiement(commande_id,transaction_id,montant,statut) VALUES(?,?,?,'ACCEPTE')")){p.setLong(1,commandeId);p.setString(2,result.transactionId());p.setBigDecimal(3,montant);p.executeUpdate();}
    try(PreparedStatement p=c.prepareStatement("UPDATE commande SET statut='PAYEE',transaction_id=? WHERE id=? AND statut='EN_ATTENTE'")){p.setString(1,result.transactionId());p.setLong(2,commandeId);if(p.executeUpdate()!=1)throw new SQLException("Commande déjà traitée");}
    try(PreparedStatement p=c.prepareStatement("UPDATE sous_commande SET statut='PAYEE' WHERE commande_id=?")){p.setLong(1,commandeId);p.executeUpdate();}
    try(PreparedStatement p=c.prepareStatement("UPDATE offre o JOIN ligne_commande l ON l.offre_id=o.id JOIN sous_commande s ON s.id=l.sous_commande_id SET o.stock_physique=o.stock_physique-l.quantite,o.stock_reserve=o.stock_reserve-l.quantite WHERE s.commande_id=?")){p.setLong(1,commandeId);p.executeUpdate();}
    c.commit(); return result;
   }catch(Exception e){c.rollback();if(e instanceof SQLException se)throw se;throw new SQLException(e);}
  }
 }
}
