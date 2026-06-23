# TP — Gestion des produits (Jakarta EE, MVC + JDBC/MySQL)

Application web Java EE qui gère un catalogue de produits (CRUD complet :
ajouter, rechercher, modifier, supprimer), structurée en couches.

## Architecture

**Couche métier**
- `dao/IProduitDao.java` — interface du DAO
- `dao/ProduitDaoImpl.java` — implémentation JDBC
- `dao/SingletonConnection.java` — connexion unique à MySQL (Singleton)
- `dao/TestDao.java` — test console du DAO
- `metier/entities/Produit.java` — entité

**Couche web**
- `web/controleurServlet.java` — contrôleur (mappé `*.do`)
- `web/ProduitModel.java` — modèle de la vue (motCle, produits, produit)
- `webapp/produits.jsp` — la vue (Bootstrap)
- `webapp/css/bootstrap.min.css` — Bootstrap servi en local

## Prérequis

- JDK 17+
- Apache Maven 3.8+
- Apache Tomcat **10.1+** (namespace `jakarta.*`)
- MySQL 8

## 1. Base de données

```bash
mysql -uroot -p < db.sql
```

Crée la base `DB_CAT`, la table `PRODUITS` et insère 3 produits.

> La connexion est configurée dans `dao/SingletonConnection.java` :
> `jdbc:mysql://localhost:3307/DB_CAT`, user `root`, mot de passe vide.
> Adaptez l'URL/port/identifiants à votre MySQL (port standard : 3306).

## 2. Compilation

```bash
mvn clean package          # génère target/TP_PRODUCTS.war
```

## 3. Déploiement

```bash
cp target/TP_PRODUCTS.war $CATALINA_HOME/webapps/
$CATALINA_HOME/bin/startup.sh
```

## 4. Utilisation

Ouvrir : `http://localhost:8080/TP_PRODUCTS/chercher.do`

- **Rechercher** : saisir un mot-clé puis « Chercher »
- **Ajouter** : remplir le formulaire puis « Ajouter »
- **Modifier** : « Editer » sur une ligne, modifier, puis « Modifier »
- **Supprimer** : « Supprimer » sur une ligne

## Routes (contrôleur `*.do`)

| URL | Action |
|-----|--------|
| `chercher.do?motCle=...` | recherche / liste |
| `saveProduit.do` (POST)  | ajout (id vide) ou modification |
| `editer.do?id=...`       | pré-remplit le formulaire |
| `supprimer.do?id=...`    | suppression |

## Note

Pilote utilisé : `com.mysql.cj.jdbc.Driver` (MySQL Connector/J 8).
Les dépendances (Connector/J, JSTL) sont gérées par Maven et incluses
automatiquement dans le `.war` (dossier `WEB-INF/lib`).
