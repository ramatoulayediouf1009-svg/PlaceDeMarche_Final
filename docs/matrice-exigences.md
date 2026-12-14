# Matrice de suivi des exigences

La colonne « statut » est volontairement prudente : une classe ou une table ne suffit pas à prouver qu'une exigence est réalisée de bout en bout.

| Référence | Sujet | État dans ce ZIP |
|---|---|---|
| EF-01 à EF-04 | Comptes, boutique, validation, adresses | Partiel : tables/modèles, écrans et logique à compléter |
| EF-05 à EF-08 | Catégories, produits, offres | Partiel : catalogue et recherche simple présents |
| EF-09 à EF-12 | Recherche à facettes, comptages, tri, pagination | À réaliser (recherche simple limitée à 50) |
| EF-13 à EF-15 | Stock, mouvements, alertes | Partiel : réservation et table d'historique prévues |
| EF-16 à EF-19 | Panier, commande multi-vendeurs, historique, annulation | Partiel : création commande/sous-commandes dans le service |
| EF-20 à EF-24 | Paiement, vérification, commissions, relevé, remboursement | Partiel : simulateur et calcul de commission présents |
| EF-25 à EF-28 | Expédition, suivi, avis | Tables/modèles présents, services et écrans à réaliser |
| EF-29 à EF-33 | Espaces par rôle, tableaux de bord, impression | À réaliser, interface JavaFX initiale seulement |

Les règles RG-01 à RG-15 doivent chacune recevoir au moins un test unitaire ou d'intégration. Le test de concurrence RG-07 est obligatoire.
