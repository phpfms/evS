# TodoList – Application de gestion de tâches

## 1. Présentation

TodoList est une application web développée en Java avec Spring Boot. Elle permet à un utilisateur de gérer une liste de tâches à réaliser.

Les fonctionnalités principales sont :
- Ajouter une tâche.
- Modifier une tâche.
- Supprimer une tâche.
- Rechercher une tâche.
- Classer les tâches par catégorie (facultatif).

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

Le projet adopte une architecture MVC minimaliste, organisée en plusieurs couches afin de séparer les responsabilités.

### Arborescence des fichiers

todolist/
├── pom.xml
├── db.properties
│
└── src/
    └── main/
        ├── java/
        │   └── pays/
        │       └── entreprise/
        │           └── todolist/
        │               ├── TodoListApplication.java
        │               │
        │               ├── controller/
        │               │   └── TaskController.java
        │               │
        │               ├── service/
        │               │   └── TaskService.java
        │               │
        │               ├── dao/
        │               │   └── TaskRepository.java
        │               │
        │               └── entities/
        │                   └── Task.java
        │
        └── resources/
            ├── templates/
            │   ├── tasks.html
            │   ├── add-task.html
            │   └── edit-task.html
            │
            ├── static/
            │   └── css/
            │       └── style.css
            │
            └── application.properties

### Rôle des différents éléments

| Élément | Rôle |
|---|---|
| `TodoListApplication.java` | Point d'entrée de l'application Spring Boot. |
| `controller` | Reçoit les requêtes HTTP et gère les réponses. |
| `service` | Contient la logique de gestion des tâches. |
| `dao` | Gère l'accès aux données via Spring Data JPA. |
| `entities` | Définit les entités JPA représentant les données. |
| `templates` | Contient les pages HTML Thymeleaf. |
| `static` | Contient les fichiers statiques, notamment le CSS. |
| `application.properties` | Contient la configuration générale de Spring Boot. |
| `db.properties` | Contient les informations de connexion à MariaDB. |

### Fonctionnement général

L'application suit le modèle **MVC (Model – View – Controller)**.

Le traitement d'une requête suit généralement ce parcours :

1. Le navigateur envoie une requête HTTP.
2. Tomcat reçoit la requête et la transmet au `DispatcherServlet`.
3. Spring MVC identifie le contrôleur correspondant.
4. Le contrôleur appelle le service.
5. Le service utilise le DAO pour accéder à la base de données.
6. Les données sont transmises à la vue Thymeleaf.
7. Une réponse HTML est renvoyée au navigateur.

## 4. Configuration de la base de données

L'application utilise MariaDB pour stocker les tâches.

Les informations de connexion sont renseignées dans un fichier `db.properties`, placé à la racine du projet, au même niveau que `pom.xml`.

Ce fichier contient notamment :
- L'URL de connexion à MariaDB.
- Le nom d'utilisateur.
- Le mot de passe.

### Création de la base de données

La base de données doit être créée avant le lancement de l'application .
La commande SQL suivante permet de créer la base si elle n'existe pas déjà :
```sql
CREATE DATABASE IF NOT EXISTS todolist
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;
```

Le fichier `application.properties` importe la configuration de la base de données avec la propriété suivante :

```properties
spring.config.import=optional:file:./db.properties
```
Dans `application.properties` il y a:
```
spring.jpa.hibernate.ddl-auto=update
```
Cela signifie que les tables sont créées automatiquement par Hibernate au premier démarrage, à partir des entités JPA. La propriété `ddl-auto=update` permet ensuite de mettre à jour le schéma sans supprimer les données existantes.

Le projet utilise **Spring Data JPA et Hibernate** pour gérer la structure de la base de données à partir des entités Java annotées avec `@Entity`.
## 5. Prérequis

| Composant | Version |
|---|---|
| **Java (JDK)** | 17 |
| **Eclipse IDE** | 2026-12 (4.42.0) |
| **Spring Tools** | 5.5.0.RELEASE |
| **MariaDB Server** | 13.1 |

## 6. Installation et lancement

Cette section décrit les étapes nécessaires pour récupérer, configurer et lancer l'application TodoList sur un nouvel ordinateur.

### 6.1. Récupérer le projet

1. Télécharger le projet au format ZIP ou le cloner depuis son dépôt Git.
2. Extraire le contenu dans un dossier de travail.
3. Vérifier la présence du fichier `pom.xml` et du dossier `src`.

### 6.2. Créer la base de données MariaDB

Ouvrir PowerShell et se connecter à MariaDB :

```powershell
$mariadb = Get-ChildItem "C:\Program Files\MariaDB*\bin\mariadb.exe" | Select-Object -First 1 -ExpandProperty FullName
& $mariadb -u root -p
```

Saisir le mot de passe `root`, puis exécuter :

```sql
CREATE DATABASE IF NOT EXISTS todolist
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;
```

Vérifier la création :

```sql
SHOW DATABASES;
EXIT;
```

### 6.3. Configurer la connexion à la base de données

Créer un fichier `db.properties` à la racine du projet, au même niveau que `pom.xml`.Il doit contenir :

```properties
spring.datasource.url=jdbc:mariadb://localhost:3306/todolist
spring.datasource.username=root
spring.datasource.password=VOTRE_MOT_DE_PASSE
spring.datasource.driver-class-name=org.mariadb.jdbc.Driver
```

Remplacer `VOTRE_MOT_DE_PASSE` par le mot de passe `root` défini lors de l'installation.

**Important :** vérifier que le fichier `application.properties`, situé dans `src/main/resources/`, importe bien `db.properties` avec la propriété suivante :

```properties
spring.config.import=optional:file:./db.properties
```

Le chemin `./db.properties` est relatif au répertoire de travail utilisé au lancement de l'application. Dans Eclipse, vérifier que ce répertoire correspond bien à la racine du projet.

### 6.4. Importer le projet dans Eclipse

1. Ouvrir Eclipse.
2. Sélectionner **File → Import → Maven → Existing Maven Projects**.
3. Sélectionner le dossier contenant `pom.xml`.
4. Cliquer sur **Finish** et attendre le téléchargement des dépendances Maven.

Si nécessaire, faire un clic droit sur le projet et sélectionner **Maven → Update Project**.

### 6.5. Installer Lombok dans Eclipse

Le projet utilise **Lombok** pour réduire le code répétitif, notamment grâce aux annotations `@Getter`, `@Setter` et `@Data`.

Pour que ces annotations soient correctement reconnues par Eclipse, il est nécessaire d'installer Lombok dans l'IDE.
1. Télécharger le fichier `lombok.jar` depuis le [site officiel de Lombok](https://projectlombok.org/download).
2. Exécuter le fichier téléchargé avec Java :
    ``` 
    java -jar lombok.jar
    ```
3. Dans la fenêtre d'installation, sélectionner le répertoire d'installation d'Eclipse si celui-ci n'est pas détecté automatiquement.
4. Cliquer sur **Install / Update**.
5. Redémarrer Eclipse.
    
**Remarque :** la dépendance Lombok est déjà déclarée dans le fichier `pom.xml` du projet. Cette installation supplémentaire permet à Eclipse de prendre en charge les annotations Lombok lors de l'édition du code.

### 6.6. Lancer l'application

1. Dans l'explorateur de projets Eclipse, ouvrir `src/main/java`.
2. Accéder au package `pays.entreprise.todolist`.
3. Faire un clic droit sur `TodoListApplication.java`.
4. Sélectionner **Run As → Spring Boot App**.

Vérifier dans la console qu'aucune erreur ne survient au démarrage.

### 6.7. Accéder à l'application

Ouvrir un navigateur et accéder à l'adresse :

`http://localhost:8080`

La page d'accueil de TodoList doit s'afficher.

Pour arrêter l'application, cliquer sur le bouton rouge **Terminate** dans la console Eclipse.

---

## 7. Documentation complémentaire

Les fonctionnalités détaillées de l'application sont décrites dans le fichier `SPECS.md`.

## 8. Exemples de fichiers de configuration

Cette section présente les exemples de configuration nécessaires au fonctionnement de l'application.

Chaque développeur doit disposer de ses propres fichiers de configuration sur son ordinateur.

### 8.1. Fichier application.properties

**Emplacement :** `src/main/resources/application.properties`

Ce fichier contient les paramètres généraux de Spring Boot ainsi que les paramètres JPA et Thymeleaf.

```properties
# Configuration generale
spring.application.name=todolist
server.port=8080

# Import de la configuration de la base de donnees
spring.config.import=optional:file:./db.properties

# Configuration JPA / Hibernate
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=false
spring.jpa.open-in-view=false

# Configuration Thymeleaf
spring.thymeleaf.cache=false
```

### 8.2. Fichier db.properties

**Emplacement :** racine du projet, au même niveau que `pom.xml`.

Ce fichier contient les paramètres de connexion à MariaDB.

```properties
# Configuration de la connexion à MariaDB

# Adresse du serveur et nom de la base de donnees
spring.datasource.url=jdbc:mariadb://localhost:3306/todolist

# Identifiants de connexion à MariaDB
spring.datasource.username=root
spring.datasource.password=VOTRE_MOT_DE_PASSE

# Pilote JDBC MariaDB
spring.datasource.driver-class-name=org.mariadb.jdbc.Driver
```

Remplacer `VOTRE_MOT_DE_PASSE` par le mot de passe configuré pour l'utilisateur MariaDB.

Si aucun mot de passe n'est défini, laisser la propriété vide.

### 8.3. Gestion des fichiers avec Git

Les fichiers `application.properties` et `db.properties` sont des fichiers de configuration locaux.

Ils ne doivent pas être envoyés sur GitHub, car ils peuvent contenir des informations propres à chaque ordinateur, notamment les identifiants de connexion à MariaDB.

Le fichier `.gitignore` doit donc contenir les règles suivantes :

```gitignore
/src/main/resources/application.properties
/db.properties
```

Chaque développeur doit créer ses propres fichiers de configuration en utilisant les exemples présentés dans cette documentation.

Ainsi, les fichiers de configuration locaux ne sont pas partagés entre les ordinateurs et chacun peut utiliser sa propre installation MariaDB.

**Rappel des ports utilisés :**

- **8080** : port utilisé par Spring Boot pour accéder à l'application web (`http://localhost:8080`).
    
- **3306** : port utilisé par MariaDB pour les connexions à la base de données.
    

Ces deux ports correspondent à deux services différents et ne doivent pas être confondus.

## 9. Désinstallation

Cette section décrit les étapes nécessaires pour supprimer l'application TodoList et les éléments associés de l'ordinateur.

### 9.1. Arrêter l'application

Avant toute désinstallation, vérifier que l'application n'est plus en cours d'exécution.

Dans Eclipse, cliquer sur le bouton rouge **Terminate** dans la console si l'application est encore active.

### 9.2. Supprimer le projet

1. Fermer le projet dans Eclipse.
    
2. Dans l'explorateur de projets, faire un clic droit sur le projet `todolist`.
    
3. Sélectionner **Delete**.
    
4. Cocher la suppression des fichiers du disque si le projet ne doit plus être conservé.
    
5. Confirmer la suppression.
    

Il est également possible de supprimer directement le dossier du projet depuis l'explorateur de fichiers Windows.

### 9.3. Supprimer la base de données (facultatif)

Si les données enregistrées dans TodoList ne doivent plus être conservées, il est possible de supprimer la base de données MariaDB.

Se connecter à MariaDB depuis PowerShell :

```
$mariadb = Get-ChildItem "C:\Program Files\MariaDB*\bin\mariadb.exe" | Select-Object -First 1 -ExpandProperty FullName
& $mariadb -u root -p
```

Puis exécuter la commande SQL suivante :

```
DROP DATABASE IF EXISTS todolist;
```

**Attention :** cette opération supprime définitivement toutes les tâches enregistrées dans la base de données. Elle est irréversible.

### 9.4. Désinstaller les outils (facultatif)

Si les outils utilisés uniquement pour ce projet ne sont plus nécessaires, il est possible de les désinstaller séparément depuis les paramètres Windows, rubrique **Applications → Applications installées**.

Les outils concernés peuvent être :

- Eclipse IDE ;
    
- Java JDK 17 ;
    
- MariaDB Server.
    

**Remarque :** ces outils peuvent être utilisés par d'autres projets. Il n'est donc pas nécessaire de les désinstaller pour supprimer uniquement TodoList.