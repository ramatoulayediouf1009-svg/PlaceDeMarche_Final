package sn.isep.modele;

import java.time.LocalDateTime;

public class Favori {

    private int id;
    private Utilisateur client;
    private Offre offre;
    private LocalDateTime dateAjout;

    public Favori(int id, Utilisateur client, Offre offre) {

        if (client == null || offre == null) {
            throw new IllegalArgumentException("Informations de favori invalides");
        }

        this.id = id;
        this.client = client;
        this.offre = offre;
        this.dateAjout = LocalDateTime.now();
    }

    public int getId() {
        return id;
    }

    public Utilisateur getClient() {
        return client;
    }

    public Offre getOffre() {
        return offre;
    }

    public LocalDateTime getDateAjout() {
        return dateAjout;
    }
}