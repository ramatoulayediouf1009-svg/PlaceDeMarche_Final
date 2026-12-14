package sn.isep.service;
import java.math.BigDecimal;
import java.util.UUID;
public class PaiementSimule implements PaiementGateway {
 public ResultatPaiement payer(BigDecimal montant,String reference){
  if(montant==null || montant.signum()<=0) return new ResultatPaiement(false,"","Montant invalide");
  return new ResultatPaiement(true,"TEST-"+UUID.randomUUID(),"Paiement de test accepté");
 }
}
