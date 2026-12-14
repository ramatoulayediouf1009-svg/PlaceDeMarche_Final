# Place de marché multi-vendeurs — ISEP

Projet Maven Java 17 / JavaFX / JDBC / MySQL 8, constitué à partir des deux travaux du binôme et organisé selon l'énoncé officiel.

## Prérequis
- JDK 17 ou supérieur
- Maven 3.9+
- MySQL 8
- Visual Studio Code avec Extension Pack for Java (ou IntelliJ/Eclipse)

## Installation
1. Créer la base et les tables : exécuter `database/schema.sql` dans MySQL Workbench ou `mysql -u root -p < database/schema.sql`.
2. Charger le jeu de démonstration : `mysql -u root -p < database/data.sql`.
3. Vérifier `src/main/resources/config.properties` (URL, utilisateur et mot de passe MySQL). Ne pas publier vos vrais identifiants.
4. À la racine du projet :
   ```bash
   mvn clean test
   mvn javafx:run
   ```
5. Packaging : `mvn package`.

## Architecture
- `modele` : POJO, records et énumérations du domaine (classes issues des deux versions).
- `dao` : contrats DAO et implémentations JDBC pour les offres et utilisateurs.
- `service` : commande multi-vendeurs transactionnelle, stock, commission et paiement simulé.
- `ui` : première interface JavaFX de consultation du catalogue et connexion.
- `util` : configuration, connexion JDBC, calcul de commission et hachage PBKDF2.
- `database` : schéma MySQL et données de démonstration.
- `docs` : diagrammes PlantUML et matrice exigences/livrables.

## Comptes de démonstration
Les comptes de `database/data.sql` utilisent le marqueur `CHANGE_ME` comme hash provisoire : ils ne permettent pas une authentification sécurisée avant initialisation d'un vrai hash PBKDF2. `PasswordHasher.hash(...)` et `PasswordHasher.verify(...)` fournissent les primitives de hachage ; l'intégration de la vérification PBKDF2 dans le DAO d'authentification reste à terminer.

## Fonctionnalités présentes dans ce socle
- Projet Maven Java 17 et lancement JavaFX.
- Consultation et recherche simple dans le catalogue avec `PreparedStatement`.
- Modèles métier couvrant les principaux concepts du sujet.
- Création transactionnelle d'une commande découpée en sous-commandes par boutique dans `CommandeService`.
- Réservation atomique du stock dans le flux de commande et service de stock.
- Calcul des commissions en `BigDecimal`.
- Interface de paiement simulé isolée derrière `PaiementGateway`.
- Tests unitaires du calcul de commission.
- Schéma SQL enrichi : utilisateurs, boutiques, catégories, produits, offres, panier, commandes, sous-commandes, paiements, expéditions, suivi, avis, adresses, attributs, mouvements de stock, demandes de boutique et remboursements.

## État d'avancement — à ne pas confondre avec une livraison finale certifiée
Ce ZIP est une **base de projet intégrée et structurée**, pas une réalisation déjà validée de toutes les 33 exigences et 15 règles de gestion. Les éléments ci-dessous doivent encore être implémentés, reliés à l'interface et testés avant remise :

1. Inscription, connexion PBKDF2 complète et autorisations par rôle.
2. DAO JDBC complets (un contrat et une implémentation par entité utile), mapping `ResultSet` manuel.
3. Écrans dédiés Client/Vendeur/Administrateur et gestion des boutiques/catégories/adresses.
4. Recherche multi-facettes avec comptages, tri et pagination SQL.
5. Expiration automatique des commandes non payées après 15 minutes et libération de stock.
6. Vérification de statut/idempotence du paiement, annulation et remboursement robuste.
7. Transitions contrôlées des sous-commandes, expéditions, événements transporteur et avis après livraison.
8. Documents avec aperçu et impression (facture, bon de préparation, étiquette, relevé vendeur).
9. Pool JDBC, cache avec invalidation, jeu de données de charge et injecteur 100 threads / 5 minutes.
10. Un test pour chacune des RG-01 à RG-15, dont un test concurrent de survente RG-07.
11. Rapport final 15–25 pages, captures, résultats de performance avant/après, dépôt Git commun et répartition réelle du travail.

## Sécurité et précautions
- Paiement exclusivement simulé : aucun paiement réel n'est effectué.
- Ne mettez jamais de secrets dans Git.
- Les comptes de démonstration ne sont pas des comptes de production.
- Vérifiez les transactions et les droits d'accès avant toute démonstration.

## Travail en binôme
Conservez vos historiques Git et attribuez clairement les tâches réellement réalisées par chaque membre. Le rapport et la soutenance doivent refléter votre compréhension du code.
