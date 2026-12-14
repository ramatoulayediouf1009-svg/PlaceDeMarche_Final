package sn.isep.modele;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class SousCommande {

    private int id;
    private Commande commande;
    private Vendeur vendeur;
    private BigDecimal montantTotal;
    private StatutSousCommande statut;
    private LocalDateTime dateCreation;

    public SousCommande(int id, Commande commande, Vendeur vendeur,
                        BigDecimal montantTotal) {

        if (commande == null || vendeur == null || montantTotal == null
                || montantTotal.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Informations invalides");
        }

        this.id = id;
        this.commande = commande;
        this.vendeur = vendeur;
        this.montantTotal = montantTotal;
        this.statut = StatutSousCommande.EN_ATTENTE;
        this.dateCreation = LocalDateTime.now();
    }

    public void changerStatut(StatutSousCommande nouveauStatut) {

        if (nouveauStatut == null) {
            throw new IllegalArgumentException("Statut invalide");
        }

        boolean transitionAutorisee =
                (statut == StatutSousCommande.EN_ATTENTE
                        && nouveauStatut == StatutSousCommande.PAYEE)
                || (statut == StatutSousCommande.PAYEE
                        && nouveauStatut == StatutSousCommande.EN_PREPARATION)
                || (statut == StatutSousCommande.EN_PREPARATION
                        && nouveauStatut == StatutSousCommande.EXPEDIEE)
                || (statut == StatutSousCommande.EXPEDIEE
                        && nouveauStatut == StatutSousCommande.LIVREE);

        if (!transitionAutorisee) {
            throw new IllegalStateException("Changement de statut interdit");
        }

        this.statut = nouveauStatut;
    }

    public int getId() {
        return id;
    }

    public Commande getCommande() {
        return commande;
    }

    public Vendeur getVendeur() {
        return vendeur;
    }

    public BigDecimal getMontantTotal() {
        return montantTotal;
    }

    public StatutSousCommande getStatut() {
        return statut;
    }

    public LocalDateTime getDateCreation() {
        return dateCreation;
    }
}