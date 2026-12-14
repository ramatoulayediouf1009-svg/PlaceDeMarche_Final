package sn.isep.modele;

public class AdresseLivraison {

    private int id;
    private Utilisateur utilisateur;
    private String rue;
    private String ville;
    private String pays;
    private String telephone;
    private boolean adresseParDefaut;

    public AdresseLivraison(int id, Utilisateur utilisateur, String rue,
                            String ville, String pays, String telephone,
                            boolean adresseParDefaut) {

        if (utilisateur == null || rue == null || rue.isBlank()
                || ville == null || ville.isBlank()
                || pays == null || pays.isBlank()) {
            throw new IllegalArgumentException("Informations invalides");
        }

        this.id = id;
        this.utilisateur = utilisateur;
        this.rue = rue;
        this.ville = ville;
        this.pays = pays;
        this.telephone = telephone;
        this.adresseParDefaut = adresseParDefaut;
    }

    public int getId() {
        return id;
    }

    public Utilisateur getUtilisateur() {
        return utilisateur;
    }

    public String getRue() {
        return rue;
    }

    public String getVille() {
        return ville;
    }

    public String getPays() {
        return pays;
    }

    public String getTelephone() {
        return telephone;
    }

    public boolean isAdresseParDefaut() {
        return adresseParDefaut;
    }

    public void setAdresseParDefaut(boolean adresseParDefaut) {
        this.adresseParDefaut = adresseParDefaut;
    }
}