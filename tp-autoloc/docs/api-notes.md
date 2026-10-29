# Notes API REST - Atelier 5

## A. Endpoints

Toutes les routes sont préfixées par `/api` grâce au `server.servlet.context-path`.
Les contrôleurs délèguent exclusivement aux interfaces de service.

| Contrôleur | Verbe et route | Service appelé | Succès | Erreurs |
|---|---|---|---|---|
| Contrat | GET `/contrats`, GET `/contrats/{id}`, POST `/contrats`, PUT `/contrats/{id}`, DELETE `/contrats/{id}` | `IContratService` | 200, 201, 204 | 400, 404 |
| Paiement | GET `/paiements`, GET `/paiements/{id}` | `IPaiementService` | 200 | 404, POST = 405 |
| Agence | CRUD `/agences` | `IAgenceService` | 200, 201, 204 | 400, 404 |
| Employe | CRUD `/employes` | `IEmployeService` | 200, 201, 204 | 400, 404 |
| Vehicule | CRUD `/vehicules` | `IVehiculeService` | 200, 201, 204 | 400, 404 |
| Equipement | CRUD `/equipements` | `IEquipementService` | 200, 201, 204 | 400, 404 |
| Client | CRUD `/clients` | `IClientService` | 200, 201, 204 | 400, 404 |
| Reservation | CRUD `/reservations` | `IReservationService` | 200, 201, 204 | 400, 404 |
| Maintenance | CRUD `/maintenances` | `IMaintenanceService` | 200, 201, 204 | 400, 404 |

## B. Annotations Jackson

`Contrat.paiements` est le côté visible et porte
`@JsonManagedReference("contrat-paiements")`. `paiement.contrat` porte la référence
inverse `@JsonBackReference("contrat-paiements")`, ce qui évite la boucle JSON.
Les autres collections inverses sont annotées `@JsonIgnore` car elles ne font pas
partie de la réponse de la ressource et ne doivent pas déclencher de sérialisation
récursive. Contrairement à `@JsonBackReference`, `@JsonIgnore` exclut complètement
la propriété de la sérialisation et de la désérialisation JSON.

## C. Postman et Swagger

Postman sert à créer et rejouer des requêtes, par exemple le scénario POST contrat
avec deux paiements puis DELETE vérifiant la cascade. Swagger UI sert à consulter le
contrat OpenAPI généré et à exécuter les mêmes endpoints avec `Try it out`.
L'interface est disponible à `/api/swagger-ui.html` et le document JSON à
`/api/v3/api-docs`.

## D. Anomalies SonarQube

| Règle / anomalie | Explication | Correction |
|---|---|---|
| Injection par attribut | Elle masque les dépendances et complique les tests. | Tous les contrôleurs utilisent un champ `final` injecté par constructeur via `@RequiredArgsConstructor`. |
| Accès repository depuis le web | Il contournerait les règles métier du service. | Les contrôleurs dépendent uniquement des interfaces `I...Service`. |
| Entités JPA exposées directement | Cela couple le contrat HTTP au modèle de persistance. | C'est conservé provisoirement conformément à l'atelier; les DTO sont prévus au chapitre 10. |

## E. Questions

1. `DispatcherServlet` reçoit la requête et utilise le mapping des contrôleurs
   (`@RequestMapping`, `@GetMapping`, etc.) pour sélectionner la méthode.
2. L'interface isole le contrôleur de l'implémentation et respecte l'inversion des
   dépendances; le contrôleur ne connaît ni repository ni détails métier.
3. POST crée une ressource et renvoie 201; DELETE réussit sans représentation et
   renvoie 204. Une ressource absente est une erreur client 404, pas une panne serveur 500.
4. Les paiements sont créés par cascade depuis Contrat, donc leur contrôleur est en
   lecture seule. Un POST `/api/paiements` reçoit 405 Method Not Allowed.
5. Exposer des entités révèle des champs internes et des associations JPA. La paire
   managed/back reference est nécessaire pour Contrat-Paiement, tandis que les listes
   inverses comme `Agence.vehicules` sont ignorées pour éviter les cycles et limiter la
   réponse.
