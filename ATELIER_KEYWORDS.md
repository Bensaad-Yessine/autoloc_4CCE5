# Atelier Keywords Spring Data JPA

## Modèle analysé

Les recherches demandées correspondent toutes à des propriétés existantes. Aucun ajout de champ au domaine n'est nécessaire.

| Entité | Champs et types | Relations |
| --- | --- | --- |
| `Vehicule` | `Long idVehicule`, `String immatriculation`, `String marque`, `String modele`, `CategorieVehicule categorie`, `BigDecimal tarifJournalier`, `StatutVehicule statut` | `List<Equipement> equipements` (`ManyToMany`), `Agence agence` (`ManyToOne`), `List<Reservation> reservations` (`OneToMany`) |
| `Agence` | `Long idAgence`, `String nom`, `String ville`, `String adresse`, `String telephone` | `List<Employe> employes` et `List<Vehicule> Vehicules` (`OneToMany`) |
| `Reservation` | `Long idReservation`, `LocalDate dateDebut`, `LocalDate dateFin`, `StatutReservation statut` | `Contrat contrat` (`OneToOne` inverse), `Vehicule vehicule` et `Client client` (`ManyToOne`) |
| `Maintenance` | `Long idMaintenance`, `LocalDate dateDebut`, `LocalDate dateFin`, `String description` | `Vehicule vehicule` (`ManyToOne`) |
| `Client` | `Long idClient`, `String nom`, `String prenom`, `String email`, `String telephone`, `String numPermis`, `LocalDate dateInscription` | `List<Reservation> Reservations` (`OneToMany`) |
| `Contrat` | `Long idContrat`, `LocalDate dateSignature`, `BigDecimal montantTotal`, `Boolean valide` | `Reservation reservation` (`OneToOne`), `List<Paiement> paiements` (`OneToMany`) |
| `Employe` | `Long idEmploye`, `String nom`, `String prenom`, `RoleEmploye role` | `Agence agence` (`ManyToOne`) |
| `Equipement` | `int idEquipement`, `String libelle` | `List<Vehicule> vehicules` (`ManyToMany` inverse) |
| `Paiement` | `Long idPaiement`, `BigDecimal montant`, `LocalDate datePaiement`, `ModePaiement modePaiement` | `Contrat contrat` (`ManyToOne`) |

Enums : `CategorieVehicule` (`CITADINE`, `BERLINE`, `SUV`, `UTILITAIRE`), `StatutVehicule` (`DISPONIBLE`, `LOUE`, `MAINTENANCE`), `StatutReservation` (`EN_ATTENTE`, `CONFIRMEE`, `ANNULEE`, `TERMINEE`), `RoleEmploye` (`AGENT`, `MANAGER`) et `ModePaiement` (`CARTE`, `ESPECES`, `VIREMENT`).

Les repositories, services et contrôleurs existants sont conservés et complétés. Les services suivent le modèle interface + implémentation (`IVehiculeService` / `IVehiculeImp`, etc.) et les contrôleurs existants sont dans le package `Controller`. Les anciennes routes CRUD restent utilisables; les routes de l'atelier sont exposées sous `/api/...`.

Springdoc était déjà présent dans le `pom.xml`; sa version a été portée à `3.0.1`, compatible avec la ligne Spring Boot 4 du projet. Swagger UI est disponible à `/swagger-ui/index.html` et le document OpenAPI à `/v3/api-docs`.

## Recherches implémentées

| N° | Entité | Attributs | Keyword(s) utilisés | Méthode du Repository | Endpoint REST |
| ---: | --- | --- | --- | --- | --- |
| 1 | Vehicule | `marque` | `By` | `findByMarque` | `GET /api/vehicules/marque?marque=Peugeot` |
| 2 | Vehicule | `categorie` | `By` | `findByCategorie` | `GET /api/vehicules/categorie?categorie=SUV` |
| 3 | Vehicule | `statut` | `By` | `findByStatut` | `GET /api/vehicules/statut?statut=DISPONIBLE` |
| 4 | Agence | `ville` | `By` | `findByVille` | `GET /api/agences/ville?ville=Tunis` |
| 5 | Vehicule | `marque` | `Containing`, `IgnoreCase` | `findByMarqueContainingIgnoreCase` | `GET /api/vehicules/marque/contient?texte=eug` |
| 6 | Vehicule | `modele` | `StartingWith` | `findByModeleStartingWith` | `GET /api/vehicules/modele/commence-par?prefixe=20` |
| 7 | Agence | `nom` | `EndingWith` | `findByNomEndingWith` | `GET /api/agences/nom/termine-par?suffixe=Tunis` |
| 8 | Vehicule | `tarifJournalier` (`BigDecimal`) | `GreaterThan` | `findByTarifJournalierGreaterThan` | `GET /api/vehicules/tarif/superieur?valeur=100` |
| 9 | Vehicule | `tarifJournalier` (`BigDecimal`) | `LessThan` | `findByTarifJournalierLessThan` | `GET /api/vehicules/tarif/inferieur?valeur=50` |
| 10 | Vehicule | `tarifJournalier` (`BigDecimal`) | `GreaterThanEqual` | `findByTarifJournalierGreaterThanEqual` | `GET /api/vehicules/tarif/superieur-ou-egal?valeur=80` |
| 11 | Vehicule | `marque`, `statut` | `And` | `findByMarqueAndStatut` | `GET /api/vehicules/marque-et-disponible?marque=Peugeot` |
| 12 | Vehicule | `categorie` | `In` | `findByCategorieIn` | `GET /api/vehicules/categorie/une-des?categories=SUV,BERLINE` |
| 13 | Vehicule | `marque`, `tarifJournalier` | `And`, `LessThan` | `findByMarqueAndTarifJournalierLessThan` | `GET /api/vehicules/marque-et-tarif-inferieur?marque=Peugeot&valeur=100` |
| 14 | Reservation | `dateDebut` (`LocalDate`) | `After` | `findByDateDebutAfter` | `GET /api/reservations/debut-apres?date=2026-01-01` |
| 15 | Reservation | `dateFin` (`LocalDate`) | `Before` | `findByDateFinBefore` | `GET /api/reservations/fin-avant?date=2026-03-01` |
| 16 | Maintenance | `dateFin` (`LocalDate`) | `Between` | `findByDateFinBetween` | `GET /api/maintenances/fin/entre?debut=2026-01-01&fin=2026-02-01` |
| 17 | Vehicule | `statut`, `tarifJournalier` | `By`, `OrderBy...Asc` | `findByStatutOrderByTarifJournalierAsc` | `GET /api/vehicules/disponibles/par-tarif-croissant` |
| 18 | Vehicule | `tarifJournalier` | `OrderBy...Desc` | `findAllByOrderByTarifJournalierDesc` | `GET /api/vehicules/par-tarif-decroissant` |

## Exemples Postman / Swagger

Base URL locale : `http://localhost:8081`.

| N° | Méthode et URL d'exemple |
| ---: | --- |
| 1 | `GET http://localhost:8081/api/vehicules/marque?marque=Peugeot` |
| 2 | `GET http://localhost:8081/api/vehicules/categorie?categorie=SUV` |
| 3 | `GET http://localhost:8081/api/vehicules/statut?statut=DISPONIBLE` |
| 4 | `GET http://localhost:8081/api/agences/ville?ville=Tunis` |
| 5 | `GET http://localhost:8081/api/vehicules/marque/contient?texte=eug` |
| 6 | `GET http://localhost:8081/api/vehicules/modele/commence-par?prefixe=20` |
| 7 | `GET http://localhost:8081/api/agences/nom/termine-par?suffixe=Tunis` |
| 8 | `GET http://localhost:8081/api/vehicules/tarif/superieur?valeur=100` |
| 9 | `GET http://localhost:8081/api/vehicules/tarif/inferieur?valeur=50` |
| 10 | `GET http://localhost:8081/api/vehicules/tarif/superieur-ou-egal?valeur=80` |
| 11 | `GET http://localhost:8081/api/vehicules/marque-et-disponible?marque=Peugeot` |
| 12 | `GET http://localhost:8081/api/vehicules/categorie/une-des?categories=SUV,BERLINE` |
| 13 | `GET http://localhost:8081/api/vehicules/marque-et-tarif-inferieur?marque=Peugeot&valeur=100` |
| 14 | `GET http://localhost:8081/api/reservations/debut-apres?date=2026-01-01` |
| 15 | `GET http://localhost:8081/api/reservations/fin-avant?date=2026-03-01` |
| 16 | `GET http://localhost:8081/api/maintenances/fin/entre?debut=2026-01-01&fin=2026-02-01` |
| 17 | `GET http://localhost:8081/api/vehicules/disponibles/par-tarif-croissant` |
| 18 | `GET http://localhost:8081/api/vehicules/par-tarif-decroissant` |

Pour le scénario 12, la liste `categories` accepte les valeurs séparées par une virgule. Pour les scénarios 14 à 16, les dates suivent le format ISO `yyyy-MM-dd`.

## Données et tests

Le fichier `src/test/resources/data.sql` fournit 8 véhicules, 3 agences, un client, 3 réservations et 2 maintenances. Il est chargé uniquement dans les tests grâce à `src/test/resources/application.properties`; H2 est une dépendance de test. `SpringDataKeywordsRepositoryTests` contient un test `@DataJpaTest` par scénario.