### Consignes: 
* Ignorez les migrations BDD
* Ne pas modifier les classes qui ont un commentaire: `// WARN: Should not be changed during the exercise
`
* Pour lancer les tests (depuis le sous-répertoire `api`) :
  * unitaires: `mvnw test`
  * integration: `mvnw integration-test`
  * tous: `mvnw verify`

### Changements faits by Rachid:

* Refactorisation du traitement des commandes avec le pattern Strategy pour les types de produits : NORMAL, SEASONAL, EXPIRABLE.
* Code plus lisible et maintenable, avec un contrôleur mince déléguant la logique métier aux stratégies dédiées.
* Couverture de tests élevée (>90%) avec des tests unitaires pour chaque type de produit.
* Notifications découplées de la logique du contrôleur et du service.
