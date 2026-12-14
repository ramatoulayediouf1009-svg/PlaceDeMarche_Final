
package sn.isep.modele;

public class Boutique {

    private int id;
    private String nom;
    private String description;
    private Vendeur vendeur;
    private StatutBoutique statut;

    public Boutique(int id, String nom, String description,
                    Vendeur vendeur, StatutBoutique statut) {

        if (vendeur == null) {
            throw new IllegalArgumentException("Un vendeur est obligatoire");
        }

        if (statut == null) {
            throw new IllegalArgumentException("Le statut est obligatoire");
        }

        this.id = id;
        this.nom = nom;
        this.description = description;
        this.vendeur = vendeur;
        this.statut = statut;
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

    public Vendeur getVendeur() {
        return vendeur;
    }

    public StatutBoutique getStatut() {
        return statut;
    }

    public void setStatut(StatutBoutique statut) {
        if (statut == null) {
            throw new IllegalArgumentException("Le statut est obligatoire");
        }
        this.statut = statut;
    }
}
