# Task Board API

API REST d'un gestionnaire de tâches de type Kanban, réalisée en Java avec Spring Boot en appliquant la **Clean Architecture** et le **TDD**.

---

## Stack technique

| Technologie | Version |
|---|---|
| Java | 25 |
| Spring Boot | 4.0.4 |
| PostgreSQL | 16.2 |
| TestContainers | - |
| Lombok | - |
| jjwt | 0.11.5 |
| springdoc / Swagger | 3.0.2 |

---

## Architecture

Le projet suit la **Clean Architecture** organisée en modules (`auth`, `board`, `task`, `core`).

Chaque module respecte la séparation suivante :

```
domain/         → Entités et règles métier (Java pur, aucune dépendance framework)
application/    → Use cases + interfaces de ports (repositories, services)
infrastructure/ → Implémentations concrètes (JPA, BCrypt, JWT, controllers REST)
```

Les dépendances vont toujours vers l'intérieur : l'infrastructure dépend de l'application, l'application dépend du domain — jamais l'inverse.

---

## Fonctionnalités

### Auth

| Méthode | Endpoint | Description | Auth |
|---|---|---|---|
| POST | `/auth/register` | Créer un compte | Non |
| POST | `/auth/login` | Se connecter — retourne un access token + refresh token | Non |
| POST | `/auth/refresh` | Rafraîchir l'access token via le refresh token | Non |
| POST | `/auth/logout` | Révoquer le refresh token | Non |

### Boards

| Méthode | Endpoint | Description | Auth |
|---|---|---|---|
| POST | `/boards` | Créer un tableau | Oui |
| GET | `/boards/{id}` | Récupérer un tableau avec ses tâches | Oui |
| DELETE | `/boards/{id}` | Supprimer un tableau | Oui |

### Tasks

| Méthode | Endpoint | Description | Auth |
|---|---|---|---|
| POST | `/tasks` | Créer une tâche dans un tableau | Oui |
| PATCH | `/tasks/{id}/status` | Changer le statut d'une tâche | Oui |

---

## Authentification JWT

Le login retourne deux tokens :

```json
{
  "accessToken": "eyJ...",
  "refreshToken": "uuid-v4",
  "message": "Connexion réussie avec succès !"
}
```

- **Access token** : JWT signé HS512, durée de vie courte (24h par défaut)
- **Refresh token** : UUID stocké en base, durée de vie longue (7 jours par défaut)

Pour accéder aux routes protégées, ajouter le header :
```
Authorization: Bearer <accessToken>
```

---

## Règles métier

### Règle 1 — Progression de statut linéaire

```
TODO → IN_PROGRESS → DONE
```

Toute progression invalide (saut ou retour en arrière) renvoie `422 Unprocessable Entity`.

### Règle 2 — Titre unique par tableau

Deux tâches d'un même `Board` ne peuvent pas avoir le même titre (`409 Conflict`).

### Règle 3 — Suppression de board bloquée

Un `Board` ne peut pas être supprimé s'il contient au moins une tâche `IN_PROGRESS` (`422 Unprocessable Entity`).

---

## Codes HTTP

| Situation | Code |
|---|---|
| Création réussie | `201 Created` |
| Succès sans contenu | `204 No Content` |
| Récupération réussie | `200 OK` |
| Entité introuvable | `404 Not Found` |
| Règle métier violée | `422 Unprocessable Entity` |
| Conflit (doublon) | `409 Conflict` |
| Non authentifié | `401 Unauthorized` |
| Données invalides | `400 Bad Request` |

---

## Lancer le projet

### Prérequis

- Docker
- Java 25

### 1. Démarrer PostgreSQL

```bash
docker compose up -d
```

### 2. Lancer l'application

```bash
./gradlew bootRun
```

L'API est disponible sur `http://localhost:9000`.

La documentation Swagger est accessible sur `http://localhost:9000/swagger-ui.html`.

---

## Variables d'environnement

| Variable | Défaut | Description |
|---|---|---|
| `SERVER_PORT` | `9000` | Port du serveur |
| `DB_URL` | `jdbc:postgresql://localhost:5464/postgres` | URL de la base de données |
| `DB_USER` | `postgres` | Utilisateur PostgreSQL |
| `DB_PASS` | `postgres` | Mot de passe PostgreSQL |
| `SECRET_KEY` | *(défini dans application.properties)* | Clé de signature JWT (HS512, min 512 bits) |
| `EXPIRATION_TIME` | `86400000` | Durée de l'access token en ms (24h) |
| `REFRESH_TOKEN_EXPIRATION` | `604800000` | Durée du refresh token en ms (7 jours) |

---

## Tests

Les tests sont organisés en deux niveaux :

- **Tests unitaires** — use cases et règles domain, sans Spring context, avec des repositories in-memory
- **Tests d'intégration (E2E)** — controllers testés end-to-end avec TestContainers (PostgreSQL réel)

```bash
./gradlew test
```
