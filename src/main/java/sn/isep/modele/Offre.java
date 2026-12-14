package sn.isep.modele;
import java.math.BigDecimal;
public record Offre(long id,String produit,String vendeur,BigDecimal prix,int stockDisponible,String etat) {
 @Override public String toString(){ return produit+" | "+vendeur+" | "+prix+" FCFA | Stock: "+stockDisponible; }
}
