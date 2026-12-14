package sn.isep.service;
import java.math.*;
public class CommissionService {
 public BigDecimal calculer(BigDecimal prix,int quantite,BigDecimal taux){
  if(prix==null || taux==null || quantite<1) throw new IllegalArgumentException("Données de commission invalides");
  return prix.multiply(BigDecimal.valueOf(quantite)).multiply(taux).setScale(2,RoundingMode.HALF_UP);
 }
 public BigDecimal netVendeur(BigDecimal sousTotal,BigDecimal commission){ return sousTotal.subtract(commission).setScale(2,RoundingMode.HALF_UP); }
}
