
# E-commerce - APPLI REST API

## Présentation du projet

E-commerce (APPLI) REST API est une application backend développée avec Java et Spring Boot. Elle permet de gérer les principales fonctionnalités d'une plateforme e-commerce à travers une API REST.

L'application permet notamment de gérer les clients, les produits, les commandes et les stocks.

Le projet adopte une architecture en couches afin de séparer les responsabilités et de faciliter la maintenance et l'évolution de l'application.

La documentation des endpoints est générée automatiquement avec Swagger / OpenAPI.

## Objectifs du projet

- Concevoir une API REST avec Spring Boot.
- Implémenter les opérations CRUD.
- Gérer les relations entre les entités avec Spring Data JPA.
- Mettre en place des DTOs pour les échanges de données.
- Séparer la logique métier des contrôleurs.
- Implémenter les règles métier d'une application e-commerce.
- Assurer la cohérence des stocks lors des commandes.
- Centraliser la gestion des exceptions.
- Documenter les endpoints avec Swagger.
- Tester les fonctionnalités avec Postman.

## Technologies utilisées

| Technologie | Description |
|---|---|
| Java 17+ | Langage de programmation |
| Spring Boot 3.x | Framework backend |
| Spring Web | Création des API REST |
| Spring Data JPA | Gestion de la persistance |
| Hibernate | Mapping objet-relationnel |
| Jakarta Validation | Validation des données |
| Lombok | Réduction du code répétitif |
| Maven | Gestion des dépendances |
| MySQL | Base de données relationnelle |
| SpringDoc OpenAPI | Documentation Swagger |
| Postman | Tests des API |

## Architecture du projet

Le projet adopte une architecture en couches basée sur les principes de séparation des responsabilités.

```text
src/main/java/com/example/ecommerce
│
├── config
│   └── OpenApiConfig.java
│
├── controller
│   ├── ClientController.java
│   ├── ProductController.java
│   └── OrderController.java
│
├── dto
│   ├── request
│   │   ├── ClientRequest.java
│   │   ├── ProductRequest.java
│   │   ├── OrderRequest.java
│   │   └── OrderItemRequest.java
│   │
│   └── response
│       ├── ClientResponse.java
│       ├── ProductResponse.java
│       ├── OrderResponse.java
│       └── OrderDetailResponse.java
│
├── entity
│   ├── Client.java
│   ├── Product.java
│   ├── Order.java
│   ├── OrderDetail.java
│   └── OrderStatus.java
│
├── exception
│   ├── BusinessException.java
│   ├── ResourceNotFoundException.java
│   └── GlobalExceptionHandler.java
│
├── mapper
│   ├── ClientMapper.java
│   ├── ProductMapper.java
│   └── OrderMapper.java
│
├── repository
│   ├── ClientRepository.java
│   ├── ProductRepository.java
│   ├── OrderRepository.java
│   └── OrderDetailRepository.java
│
└── service
    ├── ClientService.java
    ├── ProductService.java
    └── OrderService.java
```

## Fonctionnalités

### Gestion des clients

- Créer un client.
- Consulter la liste des clients.
- Consulter un client par son identifiant.
- Modifier les informations d'un client.
- Supprimer un client sans commandes associées.
- Vérifier l'unicité de l'adresse email.
- Valider les informations du client.

### Gestion des produits

- Ajouter un produit au catalogue.
- Consulter tous les produits.
- Consulter un produit par son identifiant.
- Modifier les informations d'un produit.
- Supprimer un produit sans historique de commande.
- Rechercher des produits par nom.
- Consulter les produits disponibles.
- Gérer les prix et les quantités en stock.
- Identifier les produits par une référence unique.

### Gestion des commandes

- Créer une commande pour un client.
- Ajouter plusieurs produits à une commande.
- Vérifier la disponibilité des produits.
- Vérifier les quantités disponibles.
- Calculer automatiquement le montant total.
- Conserver le prix unitaire au moment de la commande.
- Décrémenter automatiquement le stock après une commande.
- Consulter toutes les commandes.
- Consulter une commande par son identifiant.
- Consulter les commandes d'un client.
- Modifier le statut d'une commande.
- Annuler une commande et restituer le stock.

### Gestion des statuts des commandes

| Statut | Description |
|---|---|
| PENDING | Commande en attente |
| CONFIRMED | Commande confirmée |
| PAID | Commande payée |
| SHIPPED | Commande expédiée |
| DELIVERED | Commande livrée |
| CANCELLED | Commande annulée |

## Endpoints REST

L'API est accessible à partir de l'URL de base suivante :

```text
http://localhost:8080/api/v1
```

### Clients

| Méthode HTTP | Endpoint | Description |
|---|---|---|
| POST | `/clients` | Créer un client |
| GET | `/clients` | Récupérer tous les clients |
| GET | `/clients/{id}` | Récupérer un client par ID |
| PUT | `/clients/{id}` | Modifier un client |
| DELETE | `/clients/{id}` | Supprimer un client |

### Produits

| Méthode HTTP | Endpoint | Description |
|---|---|---|
| POST | `/products` | Créer un produit |
| GET | `/products` | Récupérer tous les produits |
| GET | `/products/{id}` | Récupérer un produit par ID |
| PUT | `/products/{id}` | Modifier un produit |
| DELETE | `/products/{id}` | Supprimer un produit |
| GET | `/products/search?name=ordinateur` | Rechercher des produits |
| GET | `/products/available` | Récupérer les produits disponibles |

### Commandes

| Méthode HTTP | Endpoint | Description |
|---|---|---|
| POST | `/orders` | Créer une commande |
| GET | `/orders` | Récupérer toutes les commandes |
| GET | `/orders/{id}` | Récupérer une commande par ID |
| GET | `/orders/client/{clientId}` | Récupérer les commandes d'un client |
| PATCH | `/orders/{id}/status?status=CONFIRMED` | Modifier le statut d'une commande |
| PATCH | `/orders/{id}/cancel` | Annuler une commande |

## Documentation Swagger / OpenAPI

La documentation de l'API est générée automatiquement avec SpringDoc OpenAPI.

Après le démarrage de l'application, les interfaces suivantes sont disponibles :

**Swagger UI**

```text
http://localhost:8080/swagger-ui.html
```

**Documentation OpenAPI au format JSON**

```text
http://localhost:8080/v3/api-docs
```

Swagger permet de :

- Visualiser les différents endpoints.
- Consulter les paramètres des requêtes.
- Consulter les DTOs et leurs propriétés.
- Visualiser les réponses HTTP.
- Tester directement les endpoints depuis le navigateur.

## Installation et configuration

### Prérequis

Avant de démarrer le projet, les outils suivants doivent être installés :

- JDK 17 ou supérieur.
- Maven.
- MySQL.
- IntelliJ IDEA.
- Postman pour tester les endpoints.

### 1. Cloner le repository

```bash
git clone ...

cd appli
```

### 2. Configurer la base de données

Modifier le fichier `src/main/resources/application.properties`.

Exemple de configuration avec PostgreSQL :

```properties
spring.application.name=appli
spring.datasource.username=username
spring.datasource.password=password
spring.datasource.url=jdbc:mysql://localhost:3306/db_name?useSSL=false&serverTimezone=UTC
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.jpa.show-sql=true
spring.jpa.hibernate.ddl-auto=update

spring.jpa.properties.hibernate.format_sql=true
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect

springdoc.api-docs.enabled=true
springdoc.swagger-ui.enabled=true
springdoc.swagger-ui.path=/swagger-ui.html
springdoc.swagger-ui.operations-sorter=method
springdoc.swagger-ui.tags-sorter=alpha
springdoc.swagger-ui.default-models-expand-depth=1
springdoc.api-docs.path=/v3/api-docs
```

### 3. Installer les dépendances

```bash
mvn clean install
```

### 4. Démarrer l'application

```bash
mvn spring-boot:run
```

L'application sera accessible à l'adresse :

```text
http://localhost:8080
```

## Exemples de requêtes

### Création d'un client

**POST** `/api/v1/clients`

```json
{
  "firstName": "Aby",
  "lastName": "DIALLO",
  "email": "aby-diallo@test.com",
  "address": "Dakar, Sénégal"
}
```

### Création d'un produit

**POST** `/api/v1/products`

```json
{
  "name": "Ordinateur portable",
  "description": "Ordinateur portable avec 16 Go de RAM et SSD 512 Go",
  "price": 899.99,
  "stock": 10,
  "reference": "PC-001"
}
```

### Création d'une commande

**POST** `/api/v1/orders`

```json
{
  "clientId": 1,
  "items": [
    {
      "productId": 1,
      "quantity": 2
    }
  ]
}
```

## Tests avec Postman

Une collection Postman accompagne le projet afin de tester les différentes fonctionnalités de l'API.

Les tests couvrent :

- La création et la consultation des clients.
- La modification et la suppression des clients.
- La création et la consultation des produits.
- La recherche des produits.
- La vérification des stocks.
- La création et la consultation des commandes.
- La modification des statuts.
- L'annulation des commandes.
- La vérification des réponses HTTP.
- La validation des données retournées.

### Importer la collection

1. Ouvrir Postman.
2. Cliquer sur Import.
3. Importer `appli-api.postman_collection.json`.
4. Importer `appli.postman_environment.json`.
5. Sélectionner l'environnement `APPLI - Local`.
6. Démarrer l'application Spring Boot.
7. Exécuter les requêtes dans l'ordre recommandé.

## Règles métier

L'application applique plusieurs règles métier pour garantir la cohérence des données :

- L'adresse email d'un client doit être unique.
- La référence d'un produit doit être unique.
- Le prix d'un produit doit être strictement positif.
- Le stock ne peut pas être négatif.
- Une commande doit contenir au moins un produit.
- La quantité commandée doit être supérieure à zéro.
- Le stock doit être suffisant avant la création d'une commande.
- Le prix historique d'un produit est conservé dans chaque ligne de commande.
- L'annulation d'une commande entraîne la restitution du stock.
- Un client ayant des commandes ne peut pas être supprimé.
- Un produit ayant un historique de commande ne peut pas être supprimé.


## Auteur

Projet développé avec Java et Spring Boot par Aby DIALLO.
