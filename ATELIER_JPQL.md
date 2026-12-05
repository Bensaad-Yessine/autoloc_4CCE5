# Atelier JPQL

## Analyse du modèle

Les associations nécessaires sont déjà présentes : `Vehicule.agence` est un `@ManyToOne` vers `Agence`, et `Reservation.client` est un `@ManyToOne` vers `Client`. Les identifiants sont `Agence.idAgence: Long` et `Client.idClient: Long`; aucun ajout au domaine n'est requis.

`Vehicule` expose notamment `idVehicule: Long`, `immatriculation: String`, `marque: String`, `modele: String`, `categorie: CategorieVehicule`, `tarifJournalier: BigDecimal` et `statut: StatutVehicule`. `Reservation` expose `idReservation: Long`, `dateDebut: LocalDate`, `dateFin: LocalDate`, `statut: StatutReservation`, avec les associations `vehicule` et `client`. Les côtés inverses sont `Agence.Vehicules` / `Agence.employes` et `Client.Reservations`.

Les méthodes ont été ajoutées aux repositories existants; les interfaces et implémentations de services suivent les conventions du projet. Les quatre nouveaux endpoints renvoient des records DTO sans sérialiser les relations JPA. Swagger UI est disponible à `/swagger-ui/index.html` quand l'application est démarrée.

## Requêtes

| N° | Besoin | Méthode du Repository | Requête JPQL | Endpoint REST |
| ---: | --- | --- | --- | --- |
| 1 | Véhicules appartenant à une agence | `getVehiculesByAgence(Long idAgence)` | `SELECT v FROM Vehicule v WHERE v.agence.idAgence = :idAgence` | `GET /api/vehicules/agence/{idAgence}` |
| 2 | Réservations d'un client | `getReservationsByClient(Long idClient)` | `SELECT r FROM Reservation r WHERE r.client.idClient = :idClient` | `GET /api/reservations/client/{idClient}` |
| 3 | Nombre de véhicules par agence | `countVehiculesByAgence()` | `SELECT v.agence.idAgence, COUNT(v) FROM Vehicule v GROUP BY v.agence.idAgence` | `GET /api/agences/vehicules/count` |
| 4 | Nombre de réservations par client | `countReservationsByClient()` | `SELECT r.client.idClient, COUNT(r) FROM Reservation r GROUP BY r.client.idClient` | `GET /api/clients/reservations/count` |

Les quatre requêtes utilisent JPQL et des noms de paramètres `@Param` pour les filtres par identifiant. Les deux méthodes de comptage retournent des lignes `Object[]` au repository, ensuite converties en `VehiculesParAgenceDTO` ou `ReservationsParClientDTO` dans le service.

## Appels et réponses d'exemple

Base URL locale : `http://localhost:8081`.

### 1. Véhicules d'une agence

`GET http://localhost:8081/api/vehicules/agence/1`

Paramètre de chemin : `idAgence=1`.

```json
[
  {
    "idVehicule": 1,
    "immatriculation": "TN-1001",
    "marque": "Peugeot",
    "modele": "208",
    "categorie": "CITADINE",
    "tarifJournalier": 45.00,
    "statut": "DISPONIBLE"
  }
]
```

### 2. Réservations d'un client

`GET http://localhost:8081/api/reservations/client/2`

Paramètre de chemin : `idClient=2`.

```json
[
  {
    "idReservation": 4,
    "dateDebut": "2026-04-10",
    "dateFin": "2026-04-15",
    "statut": "CONFIRMEE",
    "idVehicule": 5,
    "idClient": 2
  },
  {
    "idReservation": 5,
    "dateDebut": "2026-05-10",
    "dateFin": "2026-05-15",
    "statut": "EN_ATTENTE",
    "idVehicule": 8,
    "idClient": 2
  }
]
```

### 3. Nombre de véhicules par agence

`GET http://localhost:8081/api/agences/vehicules/count`

Aucun paramètre. Les données de test produisent les répartitions agence 1 : 3, agence 2 : 3 et agence 3 : 2.

```json
[
  { "idAgence": 1, "nombreVehicules": 3 },
  { "idAgence": 2, "nombreVehicules": 3 },
  { "idAgence": 3, "nombreVehicules": 2 }
]
```

### 4. Nombre de réservations par client

`GET http://localhost:8081/api/clients/reservations/count`

Aucun paramètre. Les données de test produisent client 1 : 3 réservations et client 2 : 2 réservations.

```json
[
  { "idClient": 1, "nombreReservations": 3 },
  { "idClient": 2, "nombreReservations": 2 }
]
```

## Données et tests

`src/test/resources/data.sql` contient 3 agences avec respectivement 3, 3 et 2 véhicules, ainsi que 2 clients ayant 3 et 2 réservations. Les quatre méthodes JPQL sont testées dans `SpringDataKeywordsRepositoryTests` avec `@DataJpaTest`.