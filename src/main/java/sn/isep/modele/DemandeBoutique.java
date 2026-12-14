
package sn.isep.modele;

import java.time.LocalDateTime;

public record DemandeBoutique(
        long id,
        long vendeurId,
        String nom,
        String description,
        String coordonneesReversement,
        StatutDemandeBoutique statut,
        LocalDateTime dateDemande
) {}
