# Retail Inventory System - Hibernate CRUD

A simple retail inventory system demonstrating Hibernate CRUD operations with JPA annotations.

## Project Structure
```
retail-inventory/
├── pom.xml
└── src/main/
    ├── java/com/inventory/
    │   ├── Product.java        # Entity class
    │   ├── HibernateUtil.java  # SessionFactory singleton
    │   ├── ProductDao.java     # CRUD operations
    │   └── Main.java           # Demo runner
    └── resources/
        └── hibernate.cfg.xml   # Hibernate + DB config
```

## Prerequisites
- Java 17+
- Maven
- MySQL running on `localhost:3306`

## Setup

1. Start MySQL and ensure credentials match `hibernate.cfg.xml` (default: `root/root`)
2. The database `retail_inventory` will be created automatically.

## Run
```bash
mvn compile exec:java -Dexec.mainClass="com.inventory.Main"
```

## ID Generation Strategies (in `Product.java`)

| Strategy   | Description                                      |
|------------|--------------------------------------------------|
| `AUTO`     | Hibernate picks strategy based on the database   |
| `IDENTITY` | Uses DB auto-increment (MySQL `AUTO_INCREMENT`)  |
| `SEQUENCE` | Uses a DB sequence object (Oracle, PostgreSQL)   |

Currently using `IDENTITY` — suitable for MySQL.

To switch strategy, change the annotation in `Product.java`:
```java
@GeneratedValue(strategy = GenerationType.AUTO)      // Auto
@GeneratedValue(strategy = GenerationType.IDENTITY)  // Identity (current)
@GeneratedValue(strategy = GenerationType.SEQUENCE)  // Sequence
```

## Operations Demonstrated
- **Insert** — Add 3 products (Laptop, Mouse, Keyboard)
- **Retrieve** — Fetch product by ID
- **Update** — Change price and quantity of a product
- **Delete** — Remove a discontinued product by ID
