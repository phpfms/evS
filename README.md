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

Les logiciels nécessaires au projet sont :

- **Java JDK 17** : pour compiler et exécuter l'application.
- **Maven** : pour gérer les dépendances du projet.
- **MariaDB Server** : pour stocker les données.
- **Eclipse IDE for Java Developers** : environnement de développement.

## 5. Installation et lancement

Cette section décrit les étapes nécessaires pour installer, configurer et lancer l'application TodoList sur un nouvel ordinateur.

### 5.1. Installer les logiciels nécessaires avec PowerShell

Ouvrir **PowerShell en tant qu'administrateur**.

Vérifier que Winget est disponible :

```powershell
winget --version
```

**Installer Java JDK 17 :**

```powershell
winget install --id EclipseAdoptium.Temurin.17.JDK --exact
```

Vérifier son installation :

```powershell
java -version
javac -version
```

Si Java est déjà installé mais n'est pas reconnu, rechercher son emplacement sur le disque :

```powershell
Get-ChildItem C:\,D:\ -Filter javac.exe -Recurse -ErrorAction SilentlyContinue | Select-Object -ExpandProperty FullName
```

Adapter les lecteurs `C:\` et `D:\` si nécessaire.

Le dossier contenant `javac.exe` est le dossier `bin` du JDK. Son dossier parent correspond au chemin à utiliser pour configurer Java.

Par exemple, si le résultat est `D:\Java\jdk-17\bin\javac.exe`, exécuter :

```powershell
$jdk = "D:\Java\jdk-17"
[Environment]::SetEnvironmentVariable("JAVA_HOME", $jdk, "Machine")

$path = [Environment]::GetEnvironmentVariable("Path", "Machine")
if (($path -split ';') -notcontains "$jdk\bin") {
    [Environment]::SetEnvironmentVariable("Path", "$path;$jdk\bin", "Machine")
}
```

Remplacer le chemin par celui trouvé sur l'ordinateur. Fermer puis rouvrir PowerShell et vérifier :

```powershell
$env:JAVA_HOME
java -version
javac -version
```

Dans Eclipse, vérifier également que le JDK 17 est sélectionné dans **Window → Preferences → Java → Installed JREs**. Si nécessaire, l'ajouter avec **Add → Standard VM**, en indiquant le dossier du JDK.

**Installer Maven :**

```powershell
winget install --id Apache.Maven --exact
```

**Installer Eclipse IDE for Java Developers :**

```powershell
winget install --id EclipseFoundation.Eclipse.Java --exact
```

**Installer MariaDB Server :**

```powershell
winget install --id MariaDB.Server --exact
```

**Important :** après les installations, fermer puis rouvrir PowerShell pour actualiser les variables d'environnement.

### 5.2. Récupérer le projet

1. Télécharger le projet au format ZIP ou le cloner depuis son dépôt Git.
2. Si le projet est téléchargé au format ZIP, extraire son contenu dans un dossier de travail, par exemple :

   `C:\Projets\TodoList`

3. Vérifier que le dossier contient le fichier `pom.xml` ainsi que le dossier `src`.

### 5.3. Créer la base de données MariaDB

Vérifier que le service MariaDB est démarré :

```powershell
Get-Service MariaDB
```

S'il est arrêté, le démarrer :

```powershell
Start-Service MariaDB
```

Se connecter à MariaDB :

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

### 5.4. Configurer la connexion à la base de données

Les informations de connexion sont stockées dans le fichier `db.properties`, situé à la racine du projet, au même niveau que le fichier `pom.xml`.

Le fichier doit contenir :

```properties
spring.datasource.url=jdbc:mariadb://localhost:3306/todolist
spring.datasource.username=root
spring.datasource.password=VOTRE_MOT_DE_PASSE
spring.datasource.driver-class-name=org.mariadb.jdbc.Driver
```

Remplacer `VOTRE_MOT_DE_PASSE` par le mot de passe `root` défini lors de l'installation.

**Important :** le fichier `db.properties` doit être explicitement importé dans la configuration Spring Boot via `application.properties`. Sa présence à la racine du projet ne suffit pas pour qu'il soit automatiquement chargé.

### 5.5. Importer le projet dans Eclipse

1. Ouvrir Eclipse.
2. Sélectionner **File → Import**.
3. Développer la catégorie **Maven**.
4. Sélectionner **Existing Maven Projects**, puis cliquer sur **Next**.
5. Sélectionner le dossier contenant le fichier `pom.xml`.
6. Cocher le projet détecté, puis cliquer sur **Finish**.
7. Attendre la fin de l'importation et du téléchargement des dépendances Maven.

Si Eclipse affiche des erreurs liées à Maven :

1. Faire un clic droit sur le projet.
2. Sélectionner **Maven → Update Project**.
3. Valider et attendre la fin de la mise à jour.

### 5.6. Lancer l'application

Dans Eclipse, ouvrir la classe principale de l'application Spring Boot, puis faire un clic droit et sélectionner **Run As → Java Application** ou **Spring Boot App**, selon les options disponibles.

Vérifier dans la console qu'aucune erreur de connexion à MariaDB n'apparaît.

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