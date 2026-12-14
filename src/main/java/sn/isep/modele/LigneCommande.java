package sn.isep.modele;

import java.math.BigDecimal;

public class LigneCommande {

    private int id;
    private SousCommande sousCommande;
    private Offre offre;
    private int quantite;
    private BigDecimal prixUnitaire;

    public LigneCommande(int id, SousCommande sousCommande,
                         Offre offre, int quantite,
                         BigDecimal prixUnitaire) {

        if (sousCommande == null || offre == null
                || quantite <= 0 || prixUnitaire == null
                || prixUnitaire.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Informations de ligne invalides");
        }

        this.id = id;
        this.sousCommande = sousCommande;
        this.offre = offre;
        this.quantite = quantite;
        this.prixUnitaire = prixUnitaire;
    }

    public BigDecimal calculerSousTotal() {
        return prixUnitaire.multiply(BigDecimal.valueOf(quantite));
    }

    public int getId() {
        return id;
    }

    public SousCommande getSousCommande() {
        return sousCommande;
    }

    public Offre getOffre() {
        return offre;
    }

    public int getQuantite() {
        return quantite;
    }

    public BigDecimal getPrixUnitaire() {
        return prixUnitaire;
    }
}
