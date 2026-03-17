README - Projet Microservices XAMPP

1. Architecture du projet

Le projet est basé sur une architecture microservices avec plusieurs services indépendants communiquant via des API REST. Chaque service a sa propre base de données.

Services principaux :

Catalog Service – Gère les produits et leurs détails.

Order Service – Gère les commandes des clients.

User Service – Gère les utilisateurs et l’authentification (si implémenté).

Diagramme simplifié :
[Client/Postman]
      |
      v
+-----------------+     +----------------+
| Catalog Service |     | Order Service  |
|   MySQL DB      |     |   MySQL DB     |
+-----------------+     +----------------+
      |                       |
      -------------------------
              |
        Communication REST

Chaque service est indépendant et expose ses endpoints pour interagir avec les données.

2. Schéma de base de données
Catalog Service

Base de données : catalog_db

CREATE TABLE products (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    description TEXT,
    price DECIMAL(10,2) NOT NULL,
    stock INT NOT NULL
);

Order Service

Base de données : orders_db

CREATE TABLE orders (
    id INT AUTO_INCREMENT PRIMARY KEY,
    product_id INT NOT NULL,
    quantity INT NOT NULL,
    total_price DECIMAL(10,2) NOT NULL,
    order_date DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (product_id) REFERENCES catalog_db.products(id)
);

3. Endpoints

| Méthode | Endpoint       | Description                |
| ------- | -------------- | -------------------------- |
| GET     | /products      | Lister tous les produits   |
| GET     | /products/{id} | Voir un produit par ID     |
| POST    | /products      | Ajouter un nouveau produit |
| PUT     | /products/{id} | Mettre à jour un produit   |
| DELETE  | /products/{id} | Supprimer un produit       |

Order Service

| Méthode | Endpoint     | Description                 |
| ------- | ------------ | --------------------------- |
| GET     | /orders      | Lister toutes les commandes |
| GET     | /orders/{id} | Voir une commande par ID    |
| POST    | /orders      | Créer une nouvelle commande |
| PUT     | /orders/{id} | Mettre à jour une commande  |
| DELETE  | /orders/{id} | Supprimer une commande      |

4. Instructions de lancement
Prérequis

XAMPP (MySQL + PHPMyAdmin)

Java JDK (version 17+)

IDE Java (IntelliJ, Eclipse, VS Code avec extension Java)

Maven (si nécessaire pour construire le projet)

Étapes

Démarrer XAMPP : Lancer Apache et MySQL.

Créer les bases de données via phpMyAdmin ou les scripts SQL fournis (create-db.sql).

Configurer les services Java :

Modifier application.properties pour chaque service avec les bonnes informations de DB :

    spring.datasource.url=jdbc:mysql://localhost:3306/catalog_db
    spring.datasource.username=root
    spring.datasource.password=

Lancer les services :

# Terminal 1 : catalog-service
cd catalog-service
./mvnw spring-boot:run

# Terminal 2 : order-service
cd order-service
./mvnw spring-boot:run

5. Exemples de requêtes

Ajouter un produit (POST /api/products)
{
  "name": "MacBook Pro",
  "description": "Laptop Apple M1",
  "price": 2000,
  "stock": 10
}
Lister les produits (GET /api/products)
[
  {
    "id": 1,
    "name": "Laptop Dell",
    "description": "Laptop i7",
    "price": 1200,
    "stock": 20
  }
]
Créer une commande valide (POST /api/orders)
{
  "productId": 1,
  "quantity": 2
}

Réponse :

{
  "id": 1,
  "orderDate": "2026-03-16T15:56:09.828454",
  "productId": 1,
  "productName": "Laptop Dell",
  "quantity": 2,
  "totalPrice": 2400.0,
  "unitPrice": 1200.0
}
Créer commande produit inexistant
{
  "productId": 999,
  "quantity": 1
}

Réponse :

{
  "status": 404,
  "error": "Produit non trouvé !"
}
Créer commande stock insuffisant
{
  "productId": 1,
  "quantity": 100
}

Réponse :

{
  "status": 400,
  "error": "Stock insuffisant !"
}
Service catalogue indisponible

Si le catalog-service n’est pas lancé et qu’on fait une requête POST /api/orders :

{
  "status": 503,
  "error": "Service catalogue indisponible"
}