# TodoList – Application de gestion de tâches

## 1. Présentation

TodoList est une application web développée en Java avec Spring Boot. Elle permet de gérer une liste de tâches à réaliser.

Une tâche est caractérisée par un nom, une date, une description et éventuellement une catégorie.

## 2. Technologies utilisées

- **Java 17** : langage de programmation.
- **Spring Boot** : framework de développement.
- **Spring MVC** : gestion des requêtes HTTP selon le modèle MVC.
- **Spring Data JPA** : gestion de la persistance des données.
- **Hibernate** : ORM pour faire le lien entre les objets Java et la base de données.
- **MariaDB** : système de gestion de base de données.
- **Thymeleaf** : moteur de templates pour générer les pages HTML.
- **Maven** : gestion des dépendances et compilation.
- **Lombok** : réduction du code répétitif.

## 3. Architecture du projet

Le projet suit une architecture en plusieurs couches afin de séparer les responsabilités :

| Couche | Rôle |
|---|---|
| `controller` | Reçoit les requêtes HTTP et gère les réponses. |
| `service` | Contient la logique métier. |
| `dao` | Gère l'accès aux données via les repositories. |
| `entities` | Définit les entités JPA. |
| `templates` | Contient les pages HTML Thymeleaf. |

### Fonctionnement général

L'application suit le modèle **MVC (Model – View – Controller)**.

Le traitement d'une requête suit généralement ce parcours :

1. Le navigateur envoie une requête HTTP.
2. Tomcat reçoit la requête et la transmet au `DispatcherServlet`.
3. Spring MVC identifie le contrôleur correspondant.
4. Le contrôleur appelle le service.
5. Le service utilise le repository pour accéder à la base de données.
6. Les données sont transmises à la vue Thymeleaf.
7. Une réponse HTML est renvoyée au navigateur.

## 4. Configuration de la base de données

Les informations de connexion doivent être renseignées dans un fichier `db.properties`, placé à la racine du projet.

Ce fichier contient notamment :
- L'URL de connexion à MariaDB.
- Le nom d'utilisateur.
- Le mot de passe.

La base de données doit être créée avant le lancement de l'application :

```sql
CREATE DATABASE todolist;
```

## 5. Prérequis

- Java 17 ou supérieur.
- Maven.
- MariaDB.
- Un IDE compatible Java (IntelliJ IDEA, Eclipse…).

## 6. Installation et lancement

1. Cloner ou télécharger le projet.
2. Créer la base de données `todolist`.
3. Configurer les informations de connexion dans `db.properties`.
4. Ouvrir le projet avec un IDE ou un terminal.
5. Lancer l'application avec Maven :

```bash
mvn spring-boot:run
```

6. Accéder à l'application depuis un navigateur :

http://localhost:8080

---

## 7. Documentation complémentaire

Les fonctionnalités détaillées de l'application sont décrites dans le fichier `SPECS.md`.