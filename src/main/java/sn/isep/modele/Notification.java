package sn.isep.modele;

import java.time.LocalDateTime;

public class Notification {

    private int id;
    private Utilisateur destinataire;
    private TypeNotification type;
    private String message;
    private LocalDateTime dateCreation;
    private boolean lue;

    public Notification(int id, Utilisateur destinataire,
                        TypeNotification type, String message) {

        if (destinataire == null || type == null
                || message == null || message.isBlank()) {
            throw new IllegalArgumentException("Informations de notification invalides");
        }

        this.id = id;
        this.destinataire = destinataire;
        this.type = type;
        this.message = message;
        this.dateCreation = LocalDateTime.now();
        this.lue = false;
    }

    public void marquerCommeLue() {
        this.lue = true;
    }

    public int getId() {
        return id;
    }

    public Utilisateur getDestinataire() {
        return destinataire;
    }

    public TypeNotification getType() {
        return type;
    }

    public String getMessage() {
        return message;
    }

    public LocalDateTime getDateCreation() {
        return dateCreation;
    }

    public boolean estLue() {
        return lue;
    }
}