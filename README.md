# Product Inventory REST API

A RESTful API for managing product inventory built with Java, Spring Boot, and PostgreSQL.

## Features

- Full CRUD operations
- Advanced filtering (category, status, price, quantity)
- PostgreSQL database with Neon
- Clean architecture (Entity, Repository, Service, Controller)
- Postman tested endpoints

## Tech Stack

Java 23 | Spring Boot 3 | PostgreSQL | JPA/Hibernate | REST API

## Getting Started

```bash
git clone https://github.com/JohnImorin/ProductInventoryAPI.git
cd ProductInventoryAPI
```

Configure `application.properties`:
```properties
spring.datasource.url=jdbc:postgresql://your-host/inventory_db
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update
```

Run:
```bash
mvn spring-boot:run
```

API runs on `http://localhost:8081`

## API Endpoints

- `GET /api/products` - Get all products
- `GET /api/products/{id}` - Get product by ID
- `POST /api/products` - Create product
- `PUT /api/products/{id}` - Update product
- `DELETE /api/products/{id}` - Delete product
- `GET /api/products/category/{category}` - Filter by category
- `GET /api/products/price?minPrice=100&maxPrice=1000` - Filter by price

## Author

John Fabrice Imorin | CS Graduate | Junior Backend Developer  
📧 johnsteiner900@gmail.com | 🔗 [LinkedIn](https://linkedin.com/in/john-fabrice-imorin-526a4722b)
