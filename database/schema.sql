CREATE DATABASE IF NOT EXISTS place_de_marche CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE place_de_marche;

CREATE TABLE utilisateur (
 id BIGINT PRIMARY KEY AUTO_INCREMENT,
 nom VARCHAR(120) NOT NULL,
 email VARCHAR(180) NOT NULL UNIQUE,
 mot_de_passe_hash VARCHAR(255) NOT NULL,
 role ENUM('CLIENT','VENDEUR','ADMIN') NOT NULL DEFAULT 'CLIENT',
 telephone VARCHAR(30),
 actif BOOLEAN NOT NULL DEFAULT TRUE,
 created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
CREATE TABLE boutique (
 id BIGINT PRIMARY KEY AUTO_INCREMENT,
 vendeur_id BIGINT NOT NULL UNIQUE,
 nom VARCHAR(150) NOT NULL,
 description TEXT,
 statut ENUM('EN_ATTENTE','VALIDEE','SUSPENDUE') NOT NULL DEFAULT 'EN_ATTENTE',
 taux_commission DECIMAL(5,4),
 FOREIGN KEY(vendeur_id) REFERENCES utilisateur(id)
);
CREATE TABLE categorie (
 id BIGINT PRIMARY KEY AUTO_INCREMENT,
 nom VARCHAR(120) NOT NULL,
 parent_id BIGINT NULL,
 taux_commission DECIMAL(5,4),
 FOREIGN KEY(parent_id) REFERENCES categorie(id)
);
CREATE TABLE produit (
 id BIGINT PRIMARY KEY AUTO_INCREMENT,
 nom VARCHAR(180) NOT NULL,
 description TEXT,
 marque VARCHAR(120),
 categorie_id BIGINT,
 FOREIGN KEY(categorie_id) REFERENCES categorie(id)
);
CREATE TABLE offre (
 id BIGINT PRIMARY KEY AUTO_INCREMENT,
 produit_id BIGINT NOT NULL,
 boutique_id BIGINT NOT NULL,
 prix DECIMAL(12,2) NOT NULL,
 stock_physique INT NOT NULL DEFAULT 0,
 stock_reserve INT NOT NULL DEFAULT 0,
 etat ENUM('NEUF','OCCASION') NOT NULL DEFAULT 'NEUF',
 active BOOLEAN NOT NULL DEFAULT TRUE,
 seuil_alerte INT NOT NULL DEFAULT 5,
 version BIGINT NOT NULL DEFAULT 0,
 UNIQUE(produit_id,boutique_id,etat),
 FOREIGN KEY(produit_id) REFERENCES produit(id),
 FOREIGN KEY(boutique_id) REFERENCES boutique(id),
 CHECK(prix >= 0), CHECK(stock_physique >= 0), CHECK(stock_reserve >= 0),
 INDEX idx_offre_prix_active(active,prix),
 INDEX idx_offre_boutique(boutique_id)
);
CREATE TABLE panier_ligne (
 id BIGINT PRIMARY KEY AUTO_INCREMENT,
 client_id BIGINT NOT NULL,
 offre_id BIGINT NOT NULL,
 quantite INT NOT NULL,
 UNIQUE(client_id,offre_id),
 FOREIGN KEY(client_id) REFERENCES utilisateur(id),
 FOREIGN KEY(offre_id) REFERENCES offre(id)
);
CREATE TABLE commande (
 id BIGINT PRIMARY KEY AUTO_INCREMENT,
 client_id BIGINT NOT NULL,
 date_creation DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
 statut ENUM('EN_ATTENTE','PAYEE','EXPIREE','ANNULEE','LIVREE') NOT NULL DEFAULT 'EN_ATTENTE',
 total DECIMAL(12,2) NOT NULL DEFAULT 0,
 transaction_id VARCHAR(150) UNIQUE,
 FOREIGN KEY(client_id) REFERENCES utilisateur(id)
);
CREATE TABLE sous_commande (
 id BIGINT PRIMARY KEY AUTO_INCREMENT,
 commande_id BIGINT NOT NULL,
 boutique_id BIGINT NOT NULL,
 statut ENUM('EN_ATTENTE','PAYEE','EN_PREPARATION','EXPEDIEE','LIVREE','ANNULEE') NOT NULL DEFAULT 'EN_ATTENTE',
 FOREIGN KEY(commande_id) REFERENCES commande(id),
 FOREIGN KEY(boutique_id) REFERENCES boutique(id)
);
CREATE TABLE ligne_commande (
 id BIGINT PRIMARY KEY AUTO_INCREMENT,
 sous_commande_id BIGINT NOT NULL,
 offre_id BIGINT NOT NULL,
 nom_produit_snapshot VARCHAR(180) NOT NULL,
 prix_unitaire DECIMAL(12,2) NOT NULL,
 quantite INT NOT NULL,
 taux_commission DECIMAL(5,4) NOT NULL,
 commission DECIMAL(12,2) NOT NULL,
 net_vendeur DECIMAL(12,2) NOT NULL,
 FOREIGN KEY(sous_commande_id) REFERENCES sous_commande(id),
 FOREIGN KEY(offre_id) REFERENCES offre(id)
);
CREATE TABLE paiement (
 id BIGINT PRIMARY KEY AUTO_INCREMENT,
 commande_id BIGINT NOT NULL,
 transaction_id VARCHAR(150) NOT NULL UNIQUE,
 montant DECIMAL(12,2) NOT NULL,
 statut ENUM('ACCEPTE','REFUSE','REMBOURSE') NOT NULL,
 date_paiement DATETIME DEFAULT CURRENT_TIMESTAMP,
 FOREIGN KEY(commande_id) REFERENCES commande(id)
);
CREATE TABLE expedition (
 id BIGINT PRIMARY KEY AUTO_INCREMENT,
 sous_commande_id BIGINT NOT NULL UNIQUE,
 transporteur VARCHAR(100) NOT NULL,
 numero_suivi VARCHAR(120) NOT NULL,
 FOREIGN KEY(sous_commande_id) REFERENCES sous_commande(id)
);
CREATE TABLE suivi_evenement (
 id BIGINT PRIMARY KEY AUTO_INCREMENT,
 expedition_id BIGINT NOT NULL,
 statut ENUM('PREPAREE','EXPEDIEE','EN_TRANSIT','LIVREE','ECHEC') NOT NULL,
 description VARCHAR(255),
 date_evenement DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
 FOREIGN KEY(expedition_id) REFERENCES expedition(id)
);
CREATE TABLE avis (
 id BIGINT PRIMARY KEY AUTO_INCREMENT,
 client_id BIGINT NOT NULL,
 ligne_commande_id BIGINT NOT NULL UNIQUE,
 note TINYINT NOT NULL CHECK(note BETWEEN 1 AND 5),
 commentaire TEXT,
 FOREIGN KEY(client_id) REFERENCES utilisateur(id),
 FOREIGN KEY(ligne_commande_id) REFERENCES ligne_commande(id)
);
CREATE FULLTEXT INDEX ft_produit_nom_desc ON produit(nom,description);


-- Compléments du cahier des charges : adresses, attributs et historique des stocks.
CREATE TABLE IF NOT EXISTS adresse_livraison (
 id BIGINT PRIMARY KEY AUTO_INCREMENT, client_id BIGINT NOT NULL, libelle VARCHAR(80), destinataire VARCHAR(150) NOT NULL,
 telephone VARCHAR(30), adresse VARCHAR(255) NOT NULL, ville VARCHAR(120) NOT NULL, region VARCHAR(120), pays VARCHAR(80) NOT NULL DEFAULT 'Sénégal',
 par_defaut BOOLEAN NOT NULL DEFAULT FALSE, FOREIGN KEY(client_id) REFERENCES utilisateur(id), INDEX idx_adresse_client(client_id)
);
CREATE TABLE IF NOT EXISTS attribut_produit (
 id BIGINT PRIMARY KEY AUTO_INCREMENT, produit_id BIGINT NOT NULL, nom VARCHAR(100) NOT NULL, valeur VARCHAR(150) NOT NULL,
 FOREIGN KEY(produit_id) REFERENCES produit(id) ON DELETE CASCADE, INDEX idx_attribut_nom_valeur(nom,valeur)
);
CREATE TABLE IF NOT EXISTS mouvement_stock (
 id BIGINT PRIMARY KEY AUTO_INCREMENT, offre_id BIGINT NOT NULL, type ENUM('ENTREE','SORTIE','RESERVATION','LIBERATION','AJUSTEMENT') NOT NULL,
 quantite INT NOT NULL, commentaire VARCHAR(255), date_mouvement DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
 FOREIGN KEY(offre_id) REFERENCES offre(id), INDEX idx_mouvement_offre_date(offre_id,date_mouvement)
);
CREATE TABLE IF NOT EXISTS demande_boutique (
 id BIGINT PRIMARY KEY AUTO_INCREMENT, vendeur_id BIGINT NOT NULL, nom VARCHAR(150) NOT NULL, description TEXT,
 coordonnees_reversement VARCHAR(255), statut ENUM('EN_ATTENTE','VALIDEE','REFUSEE') NOT NULL DEFAULT 'EN_ATTENTE',
 date_demande DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP, FOREIGN KEY(vendeur_id) REFERENCES utilisateur(id)
);
CREATE TABLE IF NOT EXISTS remboursement (
 id BIGINT PRIMARY KEY AUTO_INCREMENT, paiement_id BIGINT NOT NULL, reference_externe VARCHAR(150) UNIQUE,
 montant DECIMAL(12,2) NOT NULL, statut ENUM('DEMANDE','EFFECTUE','ECHEC') NOT NULL DEFAULT 'DEMANDE',
 date_remboursement DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP, FOREIGN KEY(paiement_id) REFERENCES paiement(id)
);
CREATE INDEX idx_commande_client_date ON commande(client_id,date_creation);
CREATE INDEX idx_sous_commande_boutique_statut ON sous_commande(boutique_id,statut);
CREATE INDEX idx_ligne_sous_commande ON ligne_commande(sous_commande_id);
