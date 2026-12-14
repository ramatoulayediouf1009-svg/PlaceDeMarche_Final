package sn.isep.modele;

import java.time.LocalDateTime;

public class Livraison {

    private int id;
    private SousCommande sousCommande;
    private String adresse;
    private String transporteur;
    private String numeroSuivi;
    private StatutLivraison statut;
    private LocalDateTime dateExpedition;
    private LocalDateTime dateLivraison;

    public Livraison(int id, SousCommande sousCommande, String adresse,
                     String transporteur, String numeroSuivi) {

        if (sousCommande == null || adresse == null || adresse.isBlank()
                || transporteur == null || transporteur.isBlank()
                || numeroSuivi == null || numeroSuivi.isBlank()) {
            throw new IllegalArgumentException("Informations de livraison invalides");
        }

        this.id = id;
        this.sousCommande = sousCommande;
        this.adresse = adresse;
        this.transporteur = transporteur;
        this.numeroSuivi = numeroSuivi;
        this.statut = StatutLivraison.EN_ATTENTE;
    }

    public void expedier() {
        if (statut != StatutLivraison.EN_ATTENTE) {
            throw new IllegalStateException("Cette livraison ne peut pas être expédiée");
        }

        statut = StatutLivraison.EN_TRANSIT;
        dateExpedition = LocalDateTime.now();
    }

    public void marquerCommeLivree() {
        if (statut != StatutLivraison.EN_TRANSIT
                && statut != StatutLivraison.EN_COURS_DE_LIVRAISON) {
            throw new IllegalStateException("Cette livraison ne peut pas être marquée comme livrée");
        }

        statut = StatutLivraison.LIVREE;
        dateLivraison = LocalDateTime.now();
    }

    public int getId() {
        return id;
    }

    public SousCommande getSousCommande() {
        return sousCommande;
    }

    public String getAdresse() {
        return adresse;
    }

    public String getTransporteur() {
        return transporteur;
    }

    public String getNumeroSuivi() {
        return numeroSuivi;
    }

    public StatutLivraison getStatut() {
        return statut;
    }

    public LocalDateTime getDateExpedition() {
        return dateExpedition;
    }

    public LocalDateTime getDateLivraison() {
        return dateLivraison;
    }
}