CREATE DATABASE IF NOT EXISTS respawn_arena CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE respawn_arena;

-- Table initiale des employés (Anomalie : mots de passe en clair, pas de rôle strict)
CREATE TABLE utilisateur (
    id INT AUTO_INCREMENT PRIMARY KEY,
    identifiant VARCHAR(50),
    mot_de_passe VARCHAR(50),
    nom_complet VARCHAR(100),
    role VARCHAR(20)
);

-- Table initiale des produits (Anomalie : fournisseur en texte libre, pas de seuil d'alerte)
CREATE TABLE article (
    id INT AUTO_INCREMENT PRIMARY KEY,
    libelle VARCHAR(100),
    categorie VARCHAR(50),
    prix VARCHAR(20),
    stock INT,
    fournisseur_nom VARCHAR(100),
    fournisseur_tel VARCHAR(20)
);

-- Table initiale des ventes (Anomalie : un seul article par vente !)
CREATE TABLE vente (
    id INT AUTO_INCREMENT PRIMARY KEY,
    date_vente VARCHAR(30),
    id_utilisateur INT,
    id_article INT,
    quantite INT,
    total VARCHAR(20)
);

-- Jeu de données initial
INSERT INTO utilisateur (identifiant, mot_de_passe, nom_complet, role) VALUES
('admin', 'admin123', 'Sarah Connor', 'MANAGER'),
('lucas', 'lucas2026', 'Lucas Martin', 'STAFF');

INSERT INTO article (libelle, categorie, prix, stock, fournisseur_nom, fournisseur_tel) VALUES
('Energy Drink 25cl', 'BOISSON', '3.50', 45, 'CyberDrinks', '0145789632'),
('Nachos Cheddar', 'SNACK', '6.00', 12, 'PixelFood', '0189562314'),
('Pass PC 1 Heure', 'PASS_JEU', '5.00', 999, 'Interne', '0000000000'),
('Maillot Respawn Arena', 'GOODIES', '35.00', 8, 'EsportGear', '0612345678');