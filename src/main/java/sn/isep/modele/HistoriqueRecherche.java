package sn.isep.modele;

import java.time.LocalDateTime;

public class HistoriqueRecherche {

    private int id;
    private Utilisateur utilisateur;
    private String motCle;
    private LocalDateTime dateRecherche;

    public HistoriqueRecherche(int id, Utilisateur utilisateur, String motCle) {

        if (utilisateur == null || motCle == null || motCle.isBlank()) {
            throw new IllegalArgumentException("Informations de recherche invalides");
        }

        this.id = id;
        this.utilisateur = utilisateur;
        this.motCle = motCle;
        this.dateRecherche = LocalDateTime.now();
    }

    public int getId() {
        return id;
    }

    public Utilisateur getUtilisateur() {
        return utilisateur;
    }

    public String getMotCle() {
        return motCle;
    }

    public LocalDateTime getDateRecherche() {
        return dateRecherche;
    }
}
