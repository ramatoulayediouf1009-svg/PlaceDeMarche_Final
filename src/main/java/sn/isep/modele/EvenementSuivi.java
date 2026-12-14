package sn.isep.modele;

import java.time.LocalDateTime;

public class EvenementSuivi {

    private int id;
    private Livraison livraison;
    private String description;
    private String statut;
    private LocalDateTime dateEvenement;

    public EvenementSuivi(int id, Livraison livraison,
                          String description, String statut) {

        if (livraison == null || description == null
                || description.isBlank() || statut == null
                || statut.isBlank()) {
            throw new IllegalArgumentException("Informations invalides");
        }

        this.id = id;
        this.livraison = livraison;
        this.description = description;
        this.statut = statut;
        this.dateEvenement = LocalDateTime.now();
    }

    public int getId() {
        return id;
    }

    public Livraison getLivraison() {
        return livraison;
    }

    public String getDescription() {
        return description;
    }

    public String getStatut() {
        return statut;
    }

    public LocalDateTime getDateEvenement() {
        return dateEvenement;
    }
}