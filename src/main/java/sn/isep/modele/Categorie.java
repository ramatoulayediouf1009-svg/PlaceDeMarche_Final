package sn.isep.modele;

public class Categorie {

    private int id;
    private String nom;
    private String description;
    private Categorie categorieParente;

    public Categorie(int id, String nom, String description,
                     Categorie categorieParente) {

        if (nom == null || nom.isBlank()) {
            throw new IllegalArgumentException("Nom invalide");
        }

        this.id = id;
        this.nom = nom;
        this.description = description;
        this.categorieParente = categorieParente;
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

    public Categorie getCategorieParente() {
        return categorieParente;
    }
}