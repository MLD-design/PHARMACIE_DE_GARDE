
-- ============================================================
-- PHARMAGARDE
-- Base : pharma_garde
-- SGBD : MariaDB / MySQL
-- Modèle : héritage Utilisateur
-- ============================================================

SET FOREIGN_KEY_CHECKS = 0;

DROP TABLE IF EXISTS permutationgarde;
DROP TABLE IF EXISTS signalement;
DROP TABLE IF EXISTS garde;
DROP TABLE IF EXISTS planning;
DROP TABLE IF EXISTS pharmacien;
DROP TABLE IF EXISTS citoyen;
DROP TABLE IF EXISTS administrateur;
DROP TABLE IF EXISTS pharmacie;
DROP TABLE IF EXISTS utilisateur;

SET FOREIGN_KEY_CHECKS = 1;

-- ============================================================
-- 1. UTILISATEUR : table parente
-- ============================================================

CREATE TABLE utilisateur (
    id BIGINT NOT NULL AUTO_INCREMENT,
    nom VARCHAR(100) NOT NULL,
    prenom VARCHAR(100) NOT NULL,
    email VARCHAR(254) NOT NULL,
    mdp VARCHAR(255) NOT NULL,
    role ENUM('ADMINISTRATEUR', 'CITOYEN', 'PHARMACIEN') NOT NULL,
    actif BOOLEAN NOT NULL DEFAULT TRUE,
    dateCreation DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,

    PRIMARY KEY (id),
    UNIQUE KEY uk_utilisateur_email (email)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================================
-- 2. ADMINISTRATEUR : hérite de Utilisateur
-- ============================================================

CREATE TABLE administrateur (
    idAdmin BIGINT NOT NULL,

    PRIMARY KEY (idAdmin),

    CONSTRAINT fk_administrateur_utilisateur
        FOREIGN KEY (idAdmin)
        REFERENCES utilisateur(id)
        ON DELETE RESTRICT
        ON UPDATE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================================
-- 3. CITOYEN : hérite de Utilisateur
-- ============================================================

CREATE TABLE citoyen (
    idCitoyen BIGINT NOT NULL,

    PRIMARY KEY (idCitoyen),

    CONSTRAINT fk_citoyen_utilisateur
        FOREIGN KEY (idCitoyen)
        REFERENCES utilisateur(id)
        ON DELETE RESTRICT
        ON UPDATE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================================
-- 4. PHARMACIE
-- ============================================================

CREATE TABLE pharmacie (
    idPharmacie INT NOT NULL AUTO_INCREMENT,
    nom VARCHAR(150) NOT NULL,
    adresse VARCHAR(254) NOT NULL,
    tel VARCHAR(30),
    longitude DECIMAL(10,7),
    latitude DECIMAL(10,7),

    PRIMARY KEY (idPharmacie)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================================
-- 5. PHARMACIEN : hérite de Utilisateur
-- ============================================================

CREATE TABLE pharmacien (
    idPharmacien BIGINT NOT NULL,
    idPharmacie INT NOT NULL,
    tel VARCHAR(30),

    PRIMARY KEY (idPharmacien),

    CONSTRAINT fk_pharmacien_utilisateur
        FOREIGN KEY (idPharmacien)
        REFERENCES utilisateur(id)
        ON DELETE RESTRICT
        ON UPDATE RESTRICT,

    CONSTRAINT fk_pharmacien_pharmacie
        FOREIGN KEY (idPharmacie)
        REFERENCES pharmacie(idPharmacie)
        ON DELETE RESTRICT
        ON UPDATE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================================
-- 6. PLANNING
-- ============================================================

CREATE TABLE planning (
    idPlanning BIGINT NOT NULL AUTO_INCREMENT,
    mois TINYINT UNSIGNED NOT NULL,
    annee SMALLINT UNSIGNED NOT NULL,
    dateCreation DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    idAdmin BIGINT NOT NULL,

    PRIMARY KEY (idPlanning),

    CONSTRAINT fk_planning_administrateur
        FOREIGN KEY (idAdmin)
        REFERENCES administrateur(idAdmin)
        ON DELETE RESTRICT
        ON UPDATE RESTRICT,

    CONSTRAINT chk_planning_mois
        CHECK (mois BETWEEN 1 AND 12)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================================
-- 7. GARDE
-- ============================================================

CREATE TABLE garde (
    idGarde BIGINT NOT NULL AUTO_INCREMENT,
    idPharmacie INT NOT NULL,
    idPharmacien BIGINT NOT NULL,
    idPlanning BIGINT NOT NULL,
    dateDebut DATETIME NOT NULL,
    dateFin DATETIME NOT NULL,
    statut VARCHAR(30) NOT NULL DEFAULT 'PLANIFIEE',

    PRIMARY KEY (idGarde),

    CONSTRAINT fk_garde_pharmacie
        FOREIGN KEY (idPharmacie)
        REFERENCES pharmacie(idPharmacie)
        ON DELETE RESTRICT
        ON UPDATE RESTRICT,

    CONSTRAINT fk_garde_pharmacien
        FOREIGN KEY (idPharmacien)
        REFERENCES pharmacien(idPharmacien)
        ON DELETE RESTRICT
        ON UPDATE RESTRICT,

    CONSTRAINT fk_garde_planning
        FOREIGN KEY (idPlanning)
        REFERENCES planning(idPlanning)
        ON DELETE RESTRICT
        ON UPDATE RESTRICT,

    CONSTRAINT chk_garde_dates
        CHECK (dateFin > dateDebut)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================================
-- 8. PERMUTATION DE GARDE
-- ============================================================

CREATE TABLE permutationgarde (
    idPermutation BIGINT NOT NULL AUTO_INCREMENT,
    idGarde BIGINT NOT NULL,
    idPharmacien BIGINT NOT NULL,
    dateDemande DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    statut VARCHAR(30) NOT NULL DEFAULT 'EN_ATTENTE',
    motif VARCHAR(500),

    PRIMARY KEY (idPermutation),

    CONSTRAINT fk_permutation_garde
        FOREIGN KEY (idGarde)
        REFERENCES garde(idGarde)
        ON DELETE RESTRICT
        ON UPDATE RESTRICT,

    CONSTRAINT fk_permutation_pharmacien
        FOREIGN KEY (idPharmacien)
        REFERENCES pharmacien(idPharmacien)
        ON DELETE RESTRICT
        ON UPDATE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================================
-- 9. SIGNALEMENT
-- ============================================================

CREATE TABLE signalement (
    idSignalement BIGINT NOT NULL AUTO_INCREMENT,
    idCitoyen BIGINT NOT NULL,
    idPharmacie INT NOT NULL,
    dateSignalement DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    description TEXT NOT NULL,
    statut VARCHAR(30) NOT NULL DEFAULT 'EN_ATTENTE',

    PRIMARY KEY (idSignalement),

    CONSTRAINT fk_signalement_citoyen
        FOREIGN KEY (idCitoyen)
        REFERENCES citoyen(idCitoyen)
        ON DELETE RESTRICT
        ON UPDATE RESTRICT,

    CONSTRAINT fk_signalement_pharmacie
        FOREIGN KEY (idPharmacie)
        REFERENCES pharmacie(idPharmacie)
        ON DELETE RESTRICT
        ON UPDATE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
