package sn.isep.modele;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Promotion {

    private int id;
    private Offre offre;
    private BigDecimal tauxReduction;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private boolean active;

    public Promotion(int id, Offre offre, BigDecimal tauxReduction,
                     LocalDate dateDebut, LocalDate dateFin) {

        if (offre == null || tauxReduction == null
                || tauxReduction.compareTo(BigDecimal.ZERO) <= 0
                || tauxReduction.compareTo(new BigDecimal("100")) > 0
                || dateDebut == null || dateFin == null
                || dateFin.isBefore(dateDebut)) {
            throw new IllegalArgumentException("Informations de promotion invalides");
        }

        this.id = id;
        this.offre = offre;
        this.tauxReduction = tauxReduction;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.active = true;
    }

    public BigDecimal calculerPrixReduit() {
        BigDecimal reduction = tauxReduction.divide(new BigDecimal("100"));
        return offre.prix().multiply(BigDecimal.ONE.subtract(reduction));
    }

    public boolean estValide() {
        LocalDate aujourdHui = LocalDate.now();
        return active
                && !aujourdHui.isBefore(dateDebut)
                && !aujourdHui.isAfter(dateFin);
    }

    public void desactiver() {
        this.active = false;
    }

    public int getId() {
        return id;
    }

    public Offre getOffre() {
        return offre;
    }

    public BigDecimal getTauxReduction() {
        return tauxReduction;
    }

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public LocalDate getDateFin() {
        return dateFin;
    }

    public boolean isActive() {
        return active;
    }
}