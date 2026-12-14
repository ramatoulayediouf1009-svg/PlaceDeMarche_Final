package sn.isep.modele;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Commission {

    private int id;
    private LigneCommande ligneCommande;
    private BigDecimal taux;
    private BigDecimal montant;
    private LocalDateTime dateCalcul;

    public Commission(int id, LigneCommande ligneCommande, BigDecimal taux) {

        if (ligneCommande == null || taux == null
                || taux.compareTo(BigDecimal.ZERO) < 0
                || taux.compareTo(new BigDecimal("100")) > 0) {
            throw new IllegalArgumentException("Informations de commission invalides");
        }

        this.id = id;
        this.ligneCommande = ligneCommande;
        this.taux = taux;
        this.montant = ligneCommande.calculerSousTotal()
                .multiply(taux)
                .divide(new BigDecimal("100"));
        this.dateCalcul = LocalDateTime.now();
    }

    public int getId() {
        return id;
    }

    public LigneCommande getLigneCommande() {
        return ligneCommande;
    }

    public BigDecimal getTaux() {
        return taux;
    }

    public BigDecimal getMontant() {
        return montant;
    }

    public LocalDateTime getDateCalcul() {
        return dateCalcul;
    }
}