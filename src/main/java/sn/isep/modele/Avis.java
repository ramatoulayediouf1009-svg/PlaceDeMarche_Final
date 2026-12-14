package sn.isep.modele;

import java.time.LocalDateTime;

public class Avis {

    private int id;
    private Utilisateur client;
    private Offre offre;
    private int note;
    private String commentaire;
    private LocalDateTime dateCreation;
    private StatutAvis statut;

    public Avis(int id, Utilisateur client, Offre offre,
                int note, String commentaire) {

        if (client == null || offre == null || note < 1 || note > 5) {
            throw new IllegalArgumentException("Informations d'avis invalides");
        }

        this.id = id;
        this.client = client;
        this.offre = offre;
        this.note = note;
        this.commentaire = commentaire;
        this.dateCreation = LocalDateTime.now();
        this.statut = StatutAvis.EN_ATTENTE;
    }

    public void changerStatut(StatutAvis nouveauStatut) {
        if (nouveauStatut == null) {
            throw new IllegalArgumentException("Statut invalide");
        }

        this.statut = nouveauStatut;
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

    public int getNote() {
        return note;
    }

    public String getCommentaire() {
        return commentaire;
    }

    public LocalDateTime getDateCreation() {
        return dateCreation;
    }

    public StatutAvis getStatut() {
        return statut;
    }
}