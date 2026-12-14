
package sn.isep.modele;

import java.math.BigDecimal;

public class Produit {

    private int id;
    private String nom;
    private String description;
    private BigDecimal prix;
    private int quantite;

    public Produit(int id, String nom, String description, BigDecimal prix, int quantite) {
        this.id = id;
        this.nom = nom;
        this.description = description;
        this.prix = prix;
        this.quantite = quantite;
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getDescription() {
        return description;
    }

    public BigDecimal getPrix() {
        return prix;
    }

    public int getQuantite() {
        return quantite;
    }
}
