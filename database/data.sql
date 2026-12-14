USE place_de_marche;
INSERT INTO utilisateur(nom,email,mot_de_passe_hash,role,telephone) VALUES
('Administrateur','admin@market.sn','CHANGE_ME','ADMIN','770000000'),
('Client Démo','client@market.sn','CHANGE_ME','CLIENT','771111111'),
('Vendeur Démo','vendeur@market.sn','CHANGE_ME','VENDEUR','772222222');
INSERT INTO boutique(vendeur_id,nom,description,statut,taux_commission)
VALUES(3,'Boutique Démo','Boutique de démonstration','VALIDEE',NULL);
INSERT INTO categorie(nom,taux_commission) VALUES('Informatique',NULL),('Téléphones',0.0800),('Accessoires',NULL);
INSERT INTO produit(nom,description,marque,categorie_id) VALUES
('Ordinateur portable','Ordinateur pour travail et études','DemoTech',1),
('Téléphone Android','Smartphone double SIM','DemoMobile',2),
('Casque audio','Casque filaire','SoundDemo',3);
INSERT INTO offre(produit_id,boutique_id,prix,stock_physique,etat) VALUES
(1,1,350000,8,'NEUF'),(2,1,125000,15,'NEUF'),(3,1,15000,30,'NEUF');
-- Les mots de passe sont volontairement à initialiser via l'écran/outil d'administration.
