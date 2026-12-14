package sn.isep.modele;

import java.time.LocalDateTime;

public class MouvementStock {

    private int id;
    private Offre offre;
    private TypeMouvementStock typeMouvement;
    private int quantite;
    private LocalDateTime dateMouvement;
    private String commentaire;

    public MouvementStock(int id, Offre offre,
                          TypeMouvementStock typeMouvement,
                          int quantite, String commentaire) {

        if (offre == null || typeMouvement == null || quantite <= 0) {
            throw new IllegalArgumentException("Informations de mouvement invalides");
        }

        this.id = id;
        this.offre = offre;
        this.typeMouvement = typeMouvement;
        this.quantite = quantite;
        this.commentaire = commentaire;
        this.dateMouvement = LocalDateTime.now();
    }

    public int getId() {
        return id;
    }

    public Offre getOffre() {
        return offre;
    }

    public TypeMouvementStock getTypeMouvement() {
        return typeMouvement;
    }

    public int getQuantite() {
        return quantite;
    }

    public LocalDateTime getDateMouvement() {
        return dateMouvement;
    }

    public String getCommentaire() {
        return commentaire;
    }
}
