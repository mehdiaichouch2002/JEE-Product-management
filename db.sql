-- Base de données du TP : DB_CAT + table PRODUITS + données d'exemple.
-- Exécuter une fois avant de lancer l'application.
--   mysql -uroot -p < db.sql

CREATE DATABASE IF NOT EXISTS DB_CAT;
USE DB_CAT;

CREATE TABLE IF NOT EXISTS PRODUITS (
    ID          BIGINT AUTO_INCREMENT PRIMARY KEY,
    DESIGNATION VARCHAR(100) NOT NULL,
    PRIX        DOUBLE NOT NULL,
    QUANTITE    INT NOT NULL
);

INSERT INTO PRODUITS (DESIGNATION, PRIX, QUANTITE) VALUES
    ('Ordi HL 3421', 980, 12),
    ('Imprimante HP LX 7600', 2300, 10),
    ('Imprimante Epson HR 450', 1300, 10);
