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
