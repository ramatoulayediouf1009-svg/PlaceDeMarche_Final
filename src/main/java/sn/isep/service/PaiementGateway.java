package sn.isep.service;
import java.math.BigDecimal;
public interface PaiementGateway { ResultatPaiement payer(BigDecimal montant,String reference); record ResultatPaiement(boolean accepte,String transactionId,String message){} }
