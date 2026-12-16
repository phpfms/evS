# SPECS – TodoList

## 1. Présentation du projet

TodoList est une application web de gestion de tâches à réaliser, développée en Java avec Spring Boot.

L'objectif est de proposer une application simple permettant à un utilisateur de gérer ses tâches depuis une interface web.

L'application doit rester minimaliste : seules les fonctionnalités essentielles sont attendues.

## 2. Objectifs fonctionnels

L'application doit permettre à l'utilisateur de :

- Consulter la liste des tâches.
- Ajouter une nouvelle tâche.
- Modifier une tâche existante.
- Supprimer une tâche.
- Rechercher une tâche par son nom.
- Associer éventuellement une catégorie à une tâche.

## 3. Gestion des tâches

### 3.1. Informations d'une tâche

Chaque tâche possède les informations suivantes :

| Champ | Description | Obligatoire |
|---|---|---|
| `id` | Identifiant unique de la tâche. | Oui (automatique) |
| `name` | Nom de la tâche. | Oui |
| `date` | Date associée à la tâche. | Oui |
| `description` | Description de la tâche. | Non |
| `category` | Catégorie de la tâche. | Non |

### 3.2. Ajouter une tâche

L'utilisateur doit pouvoir ajouter une tâche à partir d'un formulaire.

Le formulaire contient :
- Un champ pour le nom.
- Un champ pour la date.
- Un champ pour la description.
- Un champ pour la catégorie (facultatif).

Une fois le formulaire validé, la tâche est enregistrée dans la base de données et apparaît dans la liste des tâches.

Le nom et la date sont obligatoires.

### 3.3. Consulter les tâches

L'application affiche la liste des tâches enregistrées.

Chaque tâche doit présenter au minimum :
- Son nom.
- Sa date.
- Sa description, si renseignée.
- Sa catégorie, si renseignée.

Depuis cette liste, l'utilisateur doit pouvoir accéder aux actions de modification et de suppression.

### 3.4. Modifier une tâche

L'utilisateur doit pouvoir modifier une tâche existante.

Le formulaire de modification reprend les informations de la tâche sélectionnée et permet de les modifier.

Après validation, les modifications sont enregistrées dans la base de données.

### 3.5. Supprimer une tâche

L'utilisateur doit pouvoir supprimer une tâche existante.

Une confirmation avant suppression peut être proposée afin d'éviter les suppressions accidentelles.

Après suppression, la tâche disparaît de la liste.

### 3.6. Rechercher une tâche

L'utilisateur doit pouvoir rechercher une tâche à partir de son nom.

La liste affichée est filtrée selon le texte saisi.

Si aucune tâche ne correspond à la recherche, un message informatif est affiché.

## 4. Interface graphique

### 4.1. Principes généraux

L'interface doit être :
- **Minimaliste** : uniquement les éléments nécessaires.
- **Épurée** : éviter les éléments graphiques superflus.
- **Claire** : les informations doivent être facilement lisibles.
- **Fonctionnelle** : les actions doivent être simples et accessibles.
- **Cohérente** : conserver la même présentation sur toutes les pages.

L'application doit être accessible depuis un navigateur web.

### 4.2. Pages attendues

L'application comporte trois pages principales.

**Page 1 – Liste des tâches (`tasks.html`)**

Elle constitue la page d'accueil de l'application.

Elle doit contenir :
- Le titre de l'application TodoList.
- Un champ de recherche.
- Un bouton pour ajouter une tâche.
- La liste des tâches.
- Pour chaque tâche, des boutons de modification et de suppression.

Si aucune tâche n'est enregistrée, un message indique que la liste est vide.

**Page 2 – Ajouter une tâche (`add-task.html`)**

Elle contient :
- Un formulaire de création.
- Les champs nécessaires à la description de la tâche.
- Un bouton de validation.
- Un bouton permettant de revenir à la liste.

**Page 3 – Modifier une tâche (`edit-task.html`)**

Elle contient :
- Un formulaire prérempli avec les informations de la tâche sélectionnée.
- Un bouton de validation des modifications.
- Un bouton permettant d'annuler et de revenir à la liste.

La suppression d'une tâche ne nécessite pas de page dédiée : elle est directement accessible depuis la liste des tâches.

### 4.3. Présentation visuelle

Le design doit privilégier :
- Une mise en page simple et aérée.
- Une typographie lisible.
- Des couleurs sobres.
- Des boutons clairement identifiables.
- Des formulaires faciles à utiliser.

L'utilisation d'un framework graphique comme Bootstrap n'est pas obligatoire. Un simple fichier CSS suffit.

Aucune animation ou fonctionnalité graphique complexe n'est nécessaire.

## 5. Architecture technique

L'application doit respecter une architecture MVC minimaliste.

### 5.1. Technologies imposées

- **Java 17**
- **Spring Boot**
- **Spring MVC** pour gérer les requêtes HTTP.
- **Spring Data JPA** pour accéder aux données.
- **Hibernate** pour la persistance des entités.
- **MariaDB** pour stocker les tâches.
- **Thymeleaf** pour générer les pages HTML dynamiques côté serveur.
- **Maven** pour gérer les dépendances.
- **Lombok** : réduire le code répétitif dans les classes Java grâce aux annotations, notamment :
    - `@Getter` et `@Setter` : générer automatiquement les getters et setters.
    - `@NoArgsConstructor` : générer un constructeur sans argument.
    - `@AllArgsConstructor` : générer un constructeur avec tous les arguments.
    - `@ToString` : générer une méthode `toString()`.

### 5.2. Organisation du code

Le projet doit être organisé selon les packages suivants :

| Package | Responsabilité |
|---|---|
| `controller` | Gestion des requêtes HTTP et navigation entre les pages. |
| `service` | Gestion des opérations sur les tâches. |
| `dao` | Accès à la base de données via Spring Data JPA. |
| `entities` | Définition des entités JPA. |

Le contrôleur ne doit pas accéder directement à la base de données : il passe par le service, qui utilise le DAO.

### 5.3. Utilisation de Thymeleaf

Les pages HTML doivent utiliser **Thymeleaf** comme moteur de templates.

Thymeleaf permet notamment :
- D'afficher dynamiquement les tâches récupérées depuis la base de données.
- De remplir automatiquement les formulaires de modification.
- De transmettre les données des formulaires au contrôleur.
- D'afficher des messages selon le résultat des opérations.

Les pages HTML sont stockées dans `src/main/resources/templates/`.

Les fichiers CSS sont stockés dans `src/main/resources/static/css/`.

## 6. Base de données

L'application utilise une base de données MariaDB nommée `todolist`.

Une table `task` permet de stocker les tâches.

La structure minimale attendue est la suivante :

| Champ         | Type indicatif | Description                    |
| ------------- | -------------- | ------------------------------ |
| `id`          | BIGINT         | Clé primaire auto-incrémentée. |
| `name`        | VARCHAR(255)   | Nom de la tâche.               |
| `date`        | DATE           | Date associée à la tâche.      |
| `description` | TEXT           | Description de la tâche.       |
| `category`    | VARCHAR(100)   | Catégorie facultative.         |

La gestion de la création de la table est assurée par Hibernate via la configuration de Spring Boot.

## 7. Contraintes et règles de développement

- Le code doit rester simple, lisible et compréhensible.
- L'architecture doit rester minimaliste.
- Éviter les classes et interfaces inutiles.
- Ne pas multiplier les couches ou les abstractions.
- Utiliser les fonctionnalités natives de Spring Boot lorsque cela est possible.
- Utiliser Spring Data JPA pour les opérations en base de données.
- Utiliser Thymeleaf pour toutes les pages HTML dynamiques.
- Vérifier les champs obligatoires des formulaires.
- Afficher un message clair en cas d'erreur ou de liste vide.
- Les opérations doivent être persistées dans MariaDB.

Aucune authentification, gestion de comptes utilisateurs, gestion des droits ou fonctionnalité avancée n'est attendue.

## 8. Résultat attendu

À la fin du développement, l'application doit permettre de gérer entièrement une liste de tâches depuis un navigateur web.

Les opérations d'ajout, de consultation, de modification, de suppression et de recherche doivent fonctionner correctement et être persistées dans MariaDB.

L'interface doit être simple, épurée, intuitive et fonctionnelle.

**La priorité est de disposer d'une application opérationnelle, avec un code minimaliste, plutôt que de multiplier les fonctionnalités ou de complexifier l'architecture.**