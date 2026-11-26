# Notes API REST - Atelier 5

## A. Endpoints

Toutes les routes sont préfixées par `/api` grâce au `server.servlet.context-path`.
Les contrôleurs délèguent exclusivement aux interfaces de service.

| Contrôleur | Verbe et route | Service appelé | Succès | Erreurs |
|---|---|---|---|---|
| Contrat | GET `/contrats`, GET `/contrats/{id}`, POST `/contrats`, PUT `/contrats/{id}`, DELETE `/contrats/{id}` | `IContratService` | 200, 201, 204 | 400, 404 |
| Paiement | GET `/paiements`, GET `/paiements/{id}` | `IPaiementService` | 200 | 404, POST = 405 |
| Agence | CRUD `/agences` | `IAgenceService` | 200, 201, 204 | 400, 404 |
| Employe | CRUD `/employes`, PUT `/{id}/agence/{agenceId}`, PUT `/{id}/agence` | `IEmployeService` | 200, 201, 204 | 400, 404 |
| Vehicule | CRUD `/vehicules`, PUT `/{id}/agence/{agenceId}`, PUT `/{id}/agence` | `IVehiculeService` | 200, 201, 204 | 400, 404 |
| Equipement | CRUD `/equipements` | `IEquipementService` | 200, 201, 204 | 400, 404 |
| Client | CRUD `/clients` | `IClientService` | 200, 201, 204 | 400, 404 |
| Reservation | CRUD `/reservations`, PUT `/{id}/confirmer`, PUT `/{id}/annuler` | `IReservationService` | 200, 201, 204 | 400, 404 |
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
| Entités JPA exposées directement | Cela couple le contrat HTTP au modèle de persistance. | Agence, Client, Contrat, Paiement, Reservation et Vehicule utilisent leurs DTO; les autres ressources conservent leurs entités. |

## E. Questions

1. `DispatcherServlet` reçoit la requête et utilise le mapping des contrôleurs
   (`@RequestMapping`, `@GetMapping`, etc.) pour sélectionner la méthode.
2. L'interface isole le contrôleur de l'implémentation et respecte l'inversion des
   dépendances; le contrôleur ne connaît ni repository ni détails métier.
3. POST crée une ressource et renvoie 201; DELETE réussit sans représentation et
   renvoie 204. Une ressource absente est une erreur client 404, pas une panne serveur 500.
4. Les paiements sont créés par cascade depuis Contrat, donc leur contrôleur est en
   lecture seule. Un POST `/api/paiements` reçoit 405 Method Not Allowed.
5. Exposer des entités révèle des champs internes et des associations JPA. Les DTO
   limitent les données retournées pour les ressources migrées; les références Jackson
   restent utiles aux autres endpoints qui exposent encore des entités.

## F. Ateliers 6 et 7

Les réservations sont créées avec des dates ISO (`yyyy-MM-dd`). Une location de sept
jours ou plus utilise le tarif longue durée (remise de 20 %); sinon, une période
incluant un samedi ou un dimanche utilise le tarif week-end (remise de 10 %), et les
autres périodes utilisent le tarif standard. Le prix estimé est calculé à partir du
tarif journalier multiplié par le nombre de jours.

Les réservations sont validées avec Bean Validation, notamment l'ordre des dates.
Le sujet notifie les observateurs email, SMS, administrateur et statistiques lors des
événements de confirmation et d'annulation. Les opérations d'affectation d'agence
sont disponibles en PUT pour les véhicules et employés; désaffecter un élément déjà
sans agence est une opération sans effet.
