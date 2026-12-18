# Rebel Alliance Mission Planner · Starter

Point de départ du TP du module M1. L'énoncé est fourni à part (TP jour 1, 2 et 3).

## Technologies

- Java 25
- Spring Boot 4.2
- Maven (wrapper fourni)

## Lancer

Depuis IntelliJ IDEA (classe `RebelAllianceMissionPlannerApplication`), ou en ligne de commande :

```bash
mvnw.cmd spring-boot:run
mvnw.cmd clean test
```

## Ce que le starter fournit

Le **catalogue écrit en dur** du jour 1, réparti selon les couches vues en cours :

| Type (`model`) | Contrat (`repository`) | Implémentation en dur (`repository`) |
|---|---|---|
| `Vaisseau` (id, nom, capacité de passagers) | `VaisseauRepository` | `VaisseauRepositoryInMemory` |
| `Planete` (id, nom) | `PlaneteRepository` | `PlaneteRepositoryInMemory` |
| `Personnage` (id, nom) | `PersonnageRepository` | `PersonnageRepositoryInMemory` |

Les identifiants sont ceux de [SWAPI](https://swapi.dev). Les implémentations sont des beans Spring (`@Repository`) : il suffit de demander le contrat dans un constructeur.

> Les noms des classes, des attributs, des méthodes et des packages **ne sont pas imposés** : renommez, déplacez, complétez librement.

Tout le reste (missions, règles métier, API, persistance, client SWAPI) est à écrire.

## Réponses aux Questions

Question 1 (Où vit chaque règle ?) : Les règles vivent dans le service métier de la mission. C'est lui qui gère la logique des règles métier. On peut mettre les règles de base d'un nom non null dans le model par exemple
 
Question 2 : Idéalement le repository, parce que c'est lui qui gère le stockage et garantit l'unicité des ids. Le faire dans le service avec size() + 1 est simple au jour 1 et risque de créer des doublons dès qu'on pourra supprimer des missions.

Question de conception TP2 A : Ce changement est rétrocompatible. Les clients existants lisent response.missions, et ce champ ne change pas. Les nouveaux champs sont simplement ignorés par ceux qui ne s'en servent pas.

Avec un tableau JSON nu ([ {...}, {...} ]), il n'y aurait aucune place pour ces métadonnées. Il faudrait alors :

soit changer la structure de la réponse (tableau → objet). C'est un breaking change : tous les clients qui font response.forEach(...) ou response[0] cassent ;


Pourquoi 409 pour un vaisseau déjà engagé, et 422 pour un équipage trop nombreux ?

- 409 Conflict : la requête est valide, mais elle entre en conflit avec l'état actuel du serveur (le vaisseau est déjà utilisé). Elle pourra réussir plus tard, quand la mission en cours sera terminée.
- 422 Unprocessable Content : la requête est bien formée, mais son contenu ne respecte pas une règle métier (trop de membres pour le vaisseau). Elle échouera toujours tant que le client ne la corrige pas.

Pourquoi une action « terminer » plutôt qu'une modification du statut par le client ?

C'est le serveur qui contrôle le changement de statut. Il n'autorise que le passage « en cours → terminée » et refuse de terminer une mission déjà terminée (409). Si le client pouvait modifier le statut librement, il pourrait faire des changements incohérents, comme remettre une mission terminée en cours.

Où se fait la conversion ?
Dans `VaisseauRepositorySwapi`, avec la méthode privée `versVaisseau(StarshipDto)`.
C'est elle qui transforme la réponse SWAPI en `Vaisseau`. Elle récupère l'id
depuis l'URL et transforme `cargo_capacity` (une chaîne comme "1,000") en entier.
La conversion reste dans le repository, donc le service et le contrôleur ne voient
jamais le format SWAPI.

Objets distincts ?
Oui. `VaisseauPageDto` et `StarshipDto` reprennent la structure JSON de SWAPI
(pagination, noms des champs, valeurs sous forme de chaînes). `Vaisseau` est notre
modèle métier. Si SWAPI change son format, seuls les DTO et la conversion sont
à modifier.

Et si les vaisseaux venaient d'un fichier local ?
Il suffirait de créer une autre implémentation de `VaisseauRepository`
(par ex. `VaisseauRepositoryInFile`) qui lit le fichier et renvoie des `Vaisseau`.
On l'activerait par configuration, comme `swapi.actif` aujourd'hui avec
`@ConditionalOnProperty`. 

## Routes de l'API

Toutes les routes sont préfixées par `/api` et échangent du JSON. Par défaut, le serveur écoute sur `http://localhost:8080`.

### Catalogue (lecture seule)

| Méthode | Route | Description | Réponse |
|---|---|---|---|
| `GET` | `/api/vaisseaux` | Liste les vaisseaux | `{ "vaisseaux": [ { "id", "nom", "capacitePassagers" } ] }` |
| `GET` | `/api/vaisseaux/{id}` | Détail d'un vaisseau | `{ "id", "nom", "capacitePassagers" }` |
| `GET` | `/api/planetes` | Liste les planètes | `{ "planetes": [ { "id", "nom" } ] }` |
| `GET` | `/api/planetes/{id}` | Détail d'une planète | `{ "id", "nom" }` |
| `GET` | `/api/personnages` | Liste les personnages | `{ "personnages": [ { "id", "nom" } ] }` |
| `GET` | `/api/personnages/{id}` | Détail d'un personnage | `{ "id", "nom" }` |


### Missions

| Méthode | Route | Description | Réponse |
|---|---|---|---|
| `GET` | `/api/missions` | Liste les missions | `{ "missions": [ Mission ] }` |
| `GET` | `/api/missions/{id}` | Détail d'une mission | `Mission` |
| `POST` | `/api/missions` | Crée une mission | `201 Created` + en-tête `Location: /api/missions/{id}` + `Mission` |
