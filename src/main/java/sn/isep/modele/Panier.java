
package sn.isep.modele;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Panier {

    private int id;
    private Utilisateur utilisateur;
    private List<LignePanier> lignes;

    public Panier(int id, Utilisateur utilisateur) {
        if (utilisateur == null) {
            throw new IllegalArgumentException("Un utilisateur est obligatoire");
        }

        this.id = id;
        this.utilisateur = utilisateur;
        this.lignes = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public Utilisateur getUtilisateur() {
        return utilisateur;
    }

    public List<LignePanier> getLignes() {
        return Collections.unmodifiableList(lignes);
    }

    public void ajouterLigne(LignePanier ligne) {
        if (ligne == null) {
            throw new IllegalArgumentException("La ligne est obligatoire");
        }

        lignes.add(ligne);
    }

    public void vider() {
        lignes.clear();
    }
}
