package sn.isep.modele;

public class AttributProduit {

    private int id;
    private Produit produit;
    private String nom;
    private String valeur;

    public AttributProduit(int id, Produit produit, String nom, String valeur) {

        if (produit == null || nom == null || nom.isBlank()
                || valeur == null || valeur.isBlank()) {
            throw new IllegalArgumentException("Informations invalides");
        }

        this.id = id;
        this.produit = produit;
        this.nom = nom;
        this.valeur = valeur;
    }

    public int getId() {
        return id;
    }

    public Produit getProduit() {
        return produit;
    }

    public String getNom() {
        return nom;
    }

    public String getValeur() {
        return valeur;
    }
}