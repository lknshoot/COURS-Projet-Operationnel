# Projet Cours : API de gestion de commande 

API REST développée avec Spring Boot, JPA/Hibernate et MySQL.
Entités : Client; Orders, Product, OrderDetails.

## Prérequis
- Java 21
- MySQL / MariaDB demarré (XAMPP, WAMP...)

## Lancer le projet 
1. Démarrer MySQL (la base `cours_db` est créée automatiquement)
2. Lancer `CoursApplication`
3. L'API répond sur http://localhost:8081

## Endpoints 
| Méthode | URL | Description |
|---|---|---|
| GET / POST | /api/clients | Lister / créer un client |
| GET / POST | /api/products | Lister / créer un produit |
| GET / POST | /api/orders | Lister / créer une commande |

## Exemple : créer une commande 
POST /api/orders

```json
{"clientId": 1, "lines": [{"productId": 1, "quantite": 2}]}
```

## Auteur 
Khoudia Ndour 
