# Blog Management REST API

A comprehensive **RESTful Blog Management System** built using **Java, Spring Boot 3, Spring Data JPA, Hibernate, H2 Database, and Swagger OpenAPI**. The application provides CRUD operations for **Categories, Blog Posts, and Comments** with validation, pagination, sorting, global exception handling, and interactive API documentation.

---

## Features

* CRUD operations for Categories
* CRUD operations for Blog Posts
* CRUD operations for Comments
* RESTful API design
* Spring Data JPA with Hibernate
* Request validation using Bean Validation
* Global exception handling using `@RestControllerAdvice`
* Pagination and sorting support
* Swagger/OpenAPI documentation
* H2 Database
* Environment-specific configuration
* Logging configuration

---

## Tech Stack

* Java 17
* Spring Boot 3.x
* Spring Web
* Spring Data JPA
* Hibernate
* H2 Database
* Maven
* Lombok
* Swagger (SpringDoc OpenAPI)
* Postman

---

## Project Structure

```
week6-spring-blog-api
│
├── controller
├── service
├── repository
├── model
│   ├── dto
│   └── entity
├── exception
├── config
└── resources
```

---

## Database Design

### Category

| Field       | Type   |
| ----------- | ------ |
| id          | Long   |
| name        | String |
| description | String |

### Post

| Field      | Type          |
| ---------- | ------------- |
| id         | Long          |
| title      | String        |
| content    | String        |
| author     | String        |
| createdAt  | LocalDateTime |
| updatedAt  | LocalDateTime |
| categoryId | Long          |

### Comment

| Field     | Type          |
| --------- | ------------- |
| id        | Long          |
| content   | String        |
| author    | String        |
| createdAt | LocalDateTime |
| postId    | Long          |

---

## Entity Relationships

Category (1) ------ (*) Post

Post (1) ------ (*) Comment

---

## API Endpoints

### Categories

* GET `/api/categories`
* GET `/api/categories/{id}`
* POST `/api/categories`
* PUT `/api/categories/{id}`
* DELETE `/api/categories/{id}`

### Posts

* GET `/api/posts`
* GET `/api/posts/{id}`
* POST `/api/posts`
* PUT `/api/posts/{id}`
* DELETE `/api/posts/{id}`
* GET `/api/posts/category/{categoryId}`

### Comments

* GET `/api/comments/post/{postId}`
* POST `/api/comments`
* PUT `/api/comments/{id}`
* DELETE `/api/comments/{id}`

---

## Validation

* `@Valid`
* `@NotBlank`
* `@NotNull`
* `@Size`

---

## Exception Handling

* ResourceNotFoundException
* GlobalExceptionHandler
* Validation Error Handling
* Generic Exception Handling

---

## Swagger Documentation

```
http://localhost:8080/swagger-ui/index.html
```

---

## H2 Database Console

```
http://localhost:8080/h2-console
```

Database URL

```
jdbc:h2:file:./data/blogdb
```

Username

```
sa
```

Password

```
(blank)
```

---

## Running the Project

1. Clone the repository

```
git clone <repository-url>
```

2. Open the project in IntelliJ IDEA.

3. Run the application.

4. Open Swagger UI.

5. Test APIs using Swagger or Postman.

---

## Future Enhancements

* Spring Security
* JWT Authentication
* Role-Based Access Control
* PostgreSQL Integration
* Docker Support
* Unit Testing with JUnit & Mockito
* Deployment to Cloud

---

## Author

**Suchet Patil**
