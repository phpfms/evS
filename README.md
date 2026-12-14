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

## Installation et lancement

Cette section décrit toutes les étapes nécessaires pour installer, configurer et lancer l'application TodoList sur un nouvel ordinateur.

### 1. Installer les logiciels nécessaires

Avant de récupérer le projet, installer les logiciels suivants :

- **Java JDK 17** : nécessaire pour compiler et exécuter l'application. Télécharger le JDK 17 depuis [Adoptium](https://adoptium.net/).
- **Eclipse IDE for Java Developers** : environnement de développement utilisé pour ouvrir et lancer le projet. Télécharger Eclipse depuis [le site officiel](https://www.eclipse.org/downloads/).
- **MariaDB Server** : serveur de base de données utilisé pour stocker les tâches. Télécharger MariaDB depuis [le site officiel](https://mariadb.org/download/).

Après installation de Java, vérifier que celui-ci est correctement installé :

1. Ouvrir un terminal Windows (`cmd`) ou un terminal Linux.
2. Saisir la commande suivante :

   ```bash
   java -version
   ```

3. Vérifier que la version affichée est bien Java 17.

Si Java n'est pas reconnu, vérifier que le JDK est correctement installé et que la variable d'environnement `JAVA_HOME` est configurée.

### 2. Récupérer le projet

1. Télécharger le projet au format ZIP ou le cloner depuis son dépôt Git.
2. Si le projet est téléchargé au format ZIP, extraire son contenu dans un dossier de travail, par exemple :

   `C:\Projets\TodoList`

3. Vérifier que le dossier du projet contient le fichier `pom.xml` ainsi que le dossier `src`.

### 3. Créer la base de données MariaDB

1. Démarrer le service MariaDB.
2. Ouvrir un client MariaDB, par exemple HeidiSQL ou le terminal MariaDB.
3. Se connecter au serveur avec un compte disposant des droits nécessaires.
4. Exécuter la commande SQL suivante :

   ```sql
   CREATE DATABASE todolist;
   ```

5. Vérifier que la base de données `todolist` a bien été créée.

### 4. Configurer la connexion à la base de données

Les informations de connexion sont stockées dans un fichier `db.properties`, situé à la racine du projet, au même niveau que le fichier `pom.xml`.

Le fichier doit contenir les paramètres suivants :

```properties
spring.datasource.url=jdbc:mariadb://localhost:3306/todolist
spring.datasource.username=root
spring.datasource.password=VOTRE_MOT_DE_PASSE
spring.datasource.driver-class-name=org.mariadb.jdbc.Driver
```

Remplacer `VOTRE_MOT_DE_PASSE` par le mot de passe du compte MariaDB utilisé.

Si un autre compte que `root` est utilisé, modifier également la valeur de `spring.datasource.username`.

**Important :** le fichier `db.properties` doit être explicitement importé dans la configuration Spring Boot via `application.properties`. Il ne suffit pas de le placer à la racine du projet pour qu'il soit automatiquement chargé.

### 5. Importer le projet dans Eclipse

1. Ouvrir Eclipse.
2. Dans le menu, sélectionner **File → Import**.
3. Développer la catégorie **Maven**.
4. Sélectionner **Existing Maven Projects**, puis cliquer sur **Next**.
5. Cliquer sur **Browse** et sélectionner le dossier du projet, celui qui contient le fichier `pom.xml`.
6. Vérifier que le fichier `pom.xml` apparaît dans la liste des projets détectés.
7. Cocher le projet, puis cliquer sur **Finish**.
8. Attendre la fin de l'importation et du téléchargement des dépendances Maven. Cette opération peut prendre quelques minutes.

Si Eclipse affiche des erreurs liées à Maven :

1. Faire un clic droit sur le projet.
2. Sélectionner **Maven → Update Project**.
3. Valider et attendre la fin de la mise à jour.


## **6. Installation et configuration de MariaDB pour le projet Eclipse**

Cette procédure permet d'installer le serveur MariaDB, de créer la base de données TodoList et de configurer la connexion avec le projet Java dans Eclipse.

### **6.1. Ouvrir PowerShell en administrateur**

1. Ouvrir le menu Démarrer de Windows.
2. Rechercher **PowerShell**.
3. Faire un clic droit et sélectionner **Exécuter en tant qu'administrateur**.

### **6.2. Vérifier Winget**

Exécuter :

```powershell
winget --version
```

Si la commande n'est pas reconnue, installer ou mettre à jour **App Installer** depuis le Microsoft Store.

### **6.3. Télécharger et installer MariaDB Server**

Exécuter :

```powershell
winget install --id MariaDB.Server --exact
```

Pendant l'installation :

- Définir un mot de passe pour l'utilisateur `root`.
- Conserver le port par défaut `3306`.
- Installer MariaDB comme service Windows.

Documentation : [Installation de MariaDB sous Windows](https://mariadb.com/docs/server/server-management/install-and-upgrade-mariadb/installing-mariadb/binary-packages/installing-mariadb-msi-packages-on-windows).

### **6.4. Démarrer le service MariaDB**

Vérifier le service :

```powershell
Get-Service *Maria*
```

S'il est arrêté, le démarrer :

```powershell
Start-Service MariaDB
```

### **6.5. Créer la base de données TodoList**

Localiser le client MariaDB :

```powershell
$mariadb = Get-ChildItem "C:\Program Files\MariaDB*\bin\mariadb.exe" | Select-Object -First 1 -ExpandProperty FullName
```

Se connecter :

```powershell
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
```

Puis quitter :

```sql
EXIT;
```

### **6.6. Configurer le pilote JDBC dans Eclipse**

Le serveur MariaDB et le pilote JDBC sont deux éléments différents. Le serveur est installé sur Windows, tandis que le pilote **MariaDB Connector/J** permet au projet Java de communiquer avec la base de données.

Si le projet utilise Maven, vérifier que la dépendance suivante est présente dans le fichier `pom.xml` :

```xml
<dependency>
    <groupId>org.mariadb.jdbc</groupId>
    <artifactId>mariadb-java-client</artifactId>
    <version>3.5.7</version>
</dependency>
```

Dans Eclipse, actualiser ensuite le projet Maven avec **Maven > Update Project**.

### **6.7. Configurer la connexion à la base de données**

Ouvrir le fichier `db.properties`, situé à la racine du projet `eval`, et vérifier les paramètres :

```properties
spring.datasource.url=jdbc:mariadb://localhost:3306/todolist
spring.datasource.username=root
spring.datasource.password=VOTRE_MOT_DE_PASSE
spring.datasource.driver-class-name=org.mariadb.jdbc.Driver
```

Remplacer `VOTRE_MOT_DE_PASSE` par le mot de passe `root` défini lors de l'installation.

Le projet Eclipse est maintenant configuré pour communiquer avec le serveur MariaDB.

**Remarque :** cette procédure suppose que MariaDB utilise le service `MariaDB` et le port `3306`.

### 7. Lancer l'application depuis Eclipse

1. Dans l'explorateur de projets Eclipse, ouvrir `src/main/java`.
2. Accéder au package `pays.entreprise.eval`.
3. Repérer la classe principale `ToDoApplication.java`.
4. Faire un clic droit sur cette classe.
5. Sélectionner **Run As → Java Application**.
6. Consulter la fenêtre **Console** d'Eclipse.
7. Attendre que le message indiquant le démarrage de l'application Spring Boot apparaisse.

L'application est alors démarrée.
```bash
mvn spring-boot:run
```

### 8. Accéder à l'application

1. Ouvrir un navigateur Internet.
2. Saisir l'adresse suivante :

   `http://localhost:8080`

3. La page d'accueil de l'application TodoList doit s'afficher.

Pour arrêter l'application, revenir dans Eclipse et cliquer sur le bouton rouge **Terminate** dans la fenêtre Console.



### 9. Accéder à l'application depuis un navigateur :

http://localhost:8080

---

## 10. Documentation complémentaire

Les fonctionnalités détaillées de l'application sont décrites dans le fichier `SPECS.md`.