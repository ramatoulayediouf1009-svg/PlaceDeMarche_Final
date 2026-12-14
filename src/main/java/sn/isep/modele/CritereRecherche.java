package sn.isep.modele;

import java.math.BigDecimal;

public class CritereRecherche {

    private String motCle;
    private Categorie categorie;
    private BigDecimal prixMinimum;
    private BigDecimal prixMaximum;
    private Vendeur vendeur;
    private boolean disponibleUniquement;

    public CritereRecherche(String motCle, Categorie categorie,
                            BigDecimal prixMinimum, BigDecimal prixMaximum,
                            Vendeur vendeur, boolean disponibleUniquement) {

        if (prixMinimum != null && prixMinimum.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Le prix minimum est invalide");
        }

        if (prixMaximum != null && prixMaximum.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Le prix maximum est invalide");
        }

        if (prixMinimum != null && prixMaximum != null
                && prixMinimum.compareTo(prixMaximum) > 0) {
            throw new IllegalArgumentException("Intervalle de prix invalide");
        }

        this.motCle = motCle;
        this.categorie = categorie;
        this.prixMinimum = prixMinimum;
        this.prixMaximum = prixMaximum;
        this.vendeur = vendeur;
        this.disponibleUniquement = disponibleUniquement;
    }

    public String getMotCle() {
        return motCle;
    }

    public Categorie getCategorie() {
        return categorie;
    }

    public BigDecimal getPrixMinimum() {
        return prixMinimum;
    }

    public BigDecimal getPrixMaximum() {
        return prixMaximum;
    }

    public Vendeur getVendeur() {
        return vendeur;
    }

    public boolean isDisponibleUniquement() {
        return disponibleUniquement;
    }
}