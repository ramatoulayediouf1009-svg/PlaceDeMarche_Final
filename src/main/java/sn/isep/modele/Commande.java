
package sn.isep.modele;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Commande {

    private int id;
    private Utilisateur utilisateur;
    private LocalDateTime dateCommande;
    private StatutCommande statut;
    private List<SousCommande> sousCommandes;

    public Commande(int id, Utilisateur utilisateur) {

        if (utilisateur == null) {
            throw new IllegalArgumentException("Utilisateur invalide");
        }

        this.id = id;
        this.utilisateur = utilisateur;
        this.dateCommande = LocalDateTime.now();
        this.statut = StatutCommande.EN_ATTENTE;
        this.sousCommandes = new ArrayList<>();
    }

    public void ajouterSousCommande(SousCommande sousCommande) {

        if (sousCommande == null) {
            throw new IllegalArgumentException("Sous-commande invalide");
        }

        sousCommandes.add(sousCommande);
    }

    public List<SousCommande> getSousCommandes() {
        return Collections.unmodifiableList(sousCommandes);
    }

    public int getId() {
        return id;
    }

    public Utilisateur getUtilisateur() {
        return utilisateur;
    }

    public LocalDateTime getDateCommande() {
        return dateCommande;
    }

    public StatutCommande getStatut() {
        return statut;
    }

    public void changerStatut(StatutCommande nouveauStatut) {

        if (nouveauStatut == null) {
            throw new IllegalArgumentException("Statut invalide");
        }

        this.statut = nouveauStatut;
    }
}
