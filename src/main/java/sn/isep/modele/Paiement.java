package sn.isep.modele;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Paiement {

    private int id;
    private Commande commande;
    private BigDecimal montant;
    private ModePaiement modePaiement;
    private StatutPaiement statut;
    private LocalDateTime datePaiement;

    public Paiement(int id, Commande commande, BigDecimal montant,
                    ModePaiement modePaiement) {

        if (commande == null || montant == null
                || montant.compareTo(BigDecimal.ZERO) <= 0
                || modePaiement == null) {
            throw new IllegalArgumentException("Informations de paiement invalides");
        }

        this.id = id;
        this.commande = commande;
        this.montant = montant;
        this.modePaiement = modePaiement;
        this.statut = StatutPaiement.EN_ATTENTE;
        this.datePaiement = LocalDateTime.now();
    }

    public void changerStatut(StatutPaiement nouveauStatut) {
        if (nouveauStatut == null) {
            throw new IllegalArgumentException("Statut invalide");
        }
        this.statut = nouveauStatut;
    }

    public int getId() {
        return id;
    }

    public Commande getCommande() {
        return commande;
    }

    public BigDecimal getMontant() {
        return montant;
    }

    public ModePaiement getModePaiement() {
        return modePaiement;
    }

    public StatutPaiement getStatut() {
        return statut;
    }

    public LocalDateTime getDatePaiement() {
        return datePaiement;
    }
}