# Product Management REST API

## 1. Application Description

This project is a RESTful web application developed using Spring Boot. It provides an API for managing products.

The application allows users to create, retrieve, update, and delete products. Product information is stored in an H2 in-memory database using Spring Data JPA.

The API follows REST principles and implements CRUD (Create, Read, Update, Delete) operations.

## 2. Technologies Used

- Java 17
- Spring Boot
- Spring Web MVC
- Spring Data JPA
- H2 Database
- Spring Boot DevTools
- Springdoc OpenAPI / Swagger UI
- Maven

## 3. API Endpoints and Use Cases

Base URL: `http://localhost:8080`

### 3.1 Create a Product (POST)

**Endpoint:** `POST /api/v1/products`

Example request body:

```json
{
  "name": "Laptop"
}
```

**Expected result:** Returns status `201 Created` with the generated product ID and name.

### 3.2 Get All Products (GET)

**Endpoint:** `GET /api/v1/products`

**Expected result:** Returns a list of all products stored in the database.

### 3.3 Get a Product by ID (GET)

**Endpoint:** `GET /api/v1/products/{id}`

Example: `GET /api/v1/products/1`

**Expected result:** Returns the product with the specified ID.

### 3.4 Update a Product (PUT)

**Endpoint:** `PUT /api/v1/products/{id}`

Example request body:

```json
{
  "name": "MacBook"
}
```

**Expected result:** Updates the product and returns the updated information.

### 3.5 Delete a Product (DELETE)

**Endpoint:** `DELETE /api/v1/products/{id}`

Example: `DELETE /api/v1/products/1`

**Expected result:** Deletes the selected product. The successful response is `204 No Content`.

## 4. Database

The application uses an H2 in-memory database to store product information.

**Database console:** `http://localhost:8080/console`

**JDBC URL:** `jdbc:h2:mem:testdb`

**Username:** `sa`

**Password:** Leave empty.

## 5. Swagger UI

The API can be explored and tested using Swagger UI.

**Swagger URL:** `http://localhost:8080/swagger-ui/index.html`

Swagger provides an interactive interface for testing the available API endpoints.

## 6. Application Screenshots

### 6.1 Swagger UI – Available API Endpoints

![Swagger UI](swagger-ui.png)

### 6.2 Create Product – POST

![Create Product](create-product.png)

### 6.3 Get All Products – GET

![Get Products](get-products.png)

### 6.4 Update Product – PUT

![Update Product](update-product.png)

### 6.5 Delete Product – DELETE

![Delete Product](delete-product.png)

### 6.6 H2 Database Console

![H2 Database](h2-database.png)
