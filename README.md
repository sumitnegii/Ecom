# Ecom (Spring Boot) — Product Management API

A lightweight **e-commerce product backend** built with **Spring Boot**. It exposes REST APIs to manage products and supports **image upload + retrieval** using a database-backed storage model.

---

## Overview

This project provides endpoints to:
- List all products
- Fetch a product by ID
- Add a new product (including an uploaded product image)
- Retrieve the stored product image

The application uses a clean layered structure:
**Controller → Service → Repository/Entity (JPA)**.

---

## Tech Stack

- **Java 21**
- **Spring Boot (Spring MVC, Spring Data JPA)**
- **Maven**
- **H2 Database (in-memory)**
- **JPA/Hibernate**
- **Multipart file upload** (for product images)
- **Lombok** (entity boilerplate)

---

## Key Features (Hiring Manager / Recruiter Highlights)

- **REST API for product CRUD operations**
- **Image upload & serving**:
  - `POST /api/product` stores:
    - image name
    - image MIME type
    - raw image bytes (`@Lob byte[] imageData`)
  - `GET /api/product/{prodId}/image` returns the image with correct `Content-Type`
- **Entity modeling with JPA** via `Product` entity
- **Repository abstraction** using `JpaRepository`

---

## Architecture (Code Flow)

1. **`ProductController`**
   - Defines request mappings under `/api`
   - Handles multipart request for product + image
2. **`ProductService`**
   - Business logic:
     - maps `Product` fields
     - reads uploaded image bytes
     - persists data via repository
3. **`ProductRepo`**
   - `JpaRepository<Product, Integer>`
4. **`Product` Entity**
   - Includes product attributes (name, price, category, brand, availability, etc.)
   - Stores image in DB using:
     - `imageName`, `imageType`
     - `@Lob private byte[] imageData`

---

## API Endpoints

### Health / Home
- **GET** `/api/`
  - Returns: `Home page`

### Products
- **GET** `/api/products`
  - Returns: `List<Product>`

- **GET** `/api/products/{prodId}`
  - Returns: `Product` (or `null` if not found)

### Create Product (with Image)
- **POST** `/api/product`
  - Content-Type: `multipart/form-data`
  - Form fields:
    - product fields (as `Product` model attributes)
    - `image` (file upload)
  - Response: `Product` saved
  - Error handling: returns `400` with exception message

### Retrieve Product Image
- **GET** `/api/product/{prodId}/image`
  - Returns: raw image bytes (`byte[]`)
  - Sets `Content-Type` using stored `imageType`

---

## Data Model (Product Entity)

The `Product` entity includes:
- `prodId` (primary key)
- `prodName`
- `price`
- `description`
- `category`
- `dreateDate` (date field)
- `brand`
- `available` (boolean)
- `qauntity` (quantity)
- Image-related fields:
  - `imageName`
  - `imageType`
  - `@Lob imageData` (stored bytes)

---

## Setup & Run

### Prerequisites
- JDK 21
- Maven

### Run Locally
```bash
mvnw spring-boot:run
```

Server runs on the default Spring Boot port:
- **http://localhost:8080**

### H2 Database (In-memory)
Configuration is set in `application.properties`:
- `spring.datasource.url=jdbc:h2:mem:sumit`
- `spring.jpa.hibernate.ddl-auto=update`

> Note: `spring-boot-h2console` is included in dependencies, but no explicit H2 console config is provided in the shown properties.

---

## Maven Commands

- Run tests:
```bash
mvnw test
```

- Build:
```bash
mvnw clean package
```

---

## Assessed Skills / Keywords (ATS-friendly)

Spring Boot • Java 21 • REST API • Spring MVC • Spring Data JPA • Hibernate • JPA Entities • Repository pattern • Maven • Multipart Upload • File Handling • H2 Database • @Lob • Content-Type streaming • Layered Architecture

---

## Notes

- The API is currently organized under `/api`.
- Product image bytes are persisted directly in the database via `@Lob`.
