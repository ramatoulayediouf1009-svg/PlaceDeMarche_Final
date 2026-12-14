
package sn.isep.dao;

import sn.isep.modele.DemandeBoutique;
import sn.isep.modele.StatutDemandeBoutique;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface DemandeBoutiqueDao {

    // Enregistrer une nouvelle demande
    long enregistrer(DemandeBoutique demande) throws SQLException;

    // Consulter les demandes d'un utilisateur
    List<DemandeBoutique> rechercherParVendeur(long vendeurId)
            throws SQLException;

    // Consulter les demandes en attente pour l'administrateur
    List<DemandeBoutique> rechercherEnAttente() throws SQLException;

    // Modifier le statut d'une demande
    void modifierStatut(long id, StatutDemandeBoutique statut)
            throws SQLException;

    // Retrouver une demande par son identifiant
    Optional<DemandeBoutique> trouverParId(long id)
            throws SQLException;
}
