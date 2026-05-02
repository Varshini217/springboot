# 📚 Library Management System — Spring Boot Assignment

## Overview
This is a full-stack Spring Boot application managing **Books** and **Authors**.  
It demonstrates: JPA entities, Repository layer (with INNER JOIN), Service layer, Spring MVC Controllers, and JSP views.

---

## Project Structure
```
src/
├── main/
│   ├── java/com/library/
│   │   ├── LibraryApplication.java        ← Main entry point
│   │   ├── entity/
│   │   │   ├── Author.java                ← @Entity with @OneToMany
│   │   │   └── Book.java                  ← @Entity with @ManyToOne
│   │   ├── repository/
│   │   │   ├── AuthorRepository.java      ← JpaRepository + custom queries
│   │   │   └── BookRepository.java        ← JpaRepository + INNER JOIN query
│   │   ├── service/
│   │   │   ├── AuthorService.java         ← Business logic for Authors
│   │   │   ├── BookService.java           ← Business logic for Books
│   │   │   └── DataInitializer.java       ← Seeds 10 Authors + 10 Books on startup
│   │   └── controller/
│   │       ├── HomeController.java        ← Home page route
│   │       ├── AuthorController.java      ← Create, Read, Update, Delete authors
│   │       └── BookController.java        ← Create, Read, Update, Delete books
│   ├── resources/
│   │   └── application.properties         ← DB config, JSP config
│   └── webapp/WEB-INF/views/
│       ├── index.jsp                      ← Home page
│       ├── authors/
│       │   ├── list.jsp                   ← List all authors
│       │   └── form.jsp                   ← Add/Edit author form
│       └── books/
│           ├── list.jsp                   ← List all books (via INNER JOIN)
│           └── form.jsp                   ← Add/Edit book form
└── test/java/com/library/
    ├── repository/AuthorRepositoryTest.java  ← @DataJpaTest tests
    └── service/AuthorServiceTest.java        ← Mockito unit tests
```

---

## How to Run

### Prerequisites
- Java 17+
- Maven 3.6+

### Steps
```bash
# 1. Navigate to the project folder
cd library-management

# 2. Build the project
mvn clean install

# 3. Run the application
mvn spring-boot:run
```

### Access the app
| URL | Description |
|-----|-------------|
| http://localhost:8080 | Home page |
| http://localhost:8080/authors | View all authors |
| http://localhost:8080/books | View all books (INNER JOIN) |
| http://localhost:8080/h2-console | H2 Database Console |

> **H2 Console settings:** JDBC URL: `jdbc:h2:mem:librarydb` · Username: `sa` · Password: *(empty)*

---

## Features Implemented

### ✅ Entity Classes
- `Author` — @Entity, @Id, @OneToMany relationship to Book
- `Book` — @Entity, @Id, @ManyToOne relationship to Author

### ✅ Repository Layer (JpaRepository)
- `AuthorRepository` — custom queries: findByName, findByNationality, findByEmail
- `BookRepository` — INNER JOIN query between Books and Authors

### ✅ Service Layer
- `AuthorService` — full CRUD + email uniqueness validation
- `BookService` — full CRUD + integration with AuthorRepository

### ✅ Controller Layer (Spring MVC)
- `AuthorController` — GET/POST routes for list, add, edit, delete
- `BookController` — GET/POST routes for list, add, edit, delete
- Exception handling with flash attributes and user-friendly error messages

### ✅ View Layer (JSP + JSTL)
- Styled JSP pages for listing, adding, and editing entities
- JSTL `<c:forEach>`, `<c:if>`, `<c:choose>` used for data binding
- CSS styling applied to all pages

### ✅ Sample Data
- `DataInitializer` seeds **10 Authors** and **10 Books** on every startup

### ✅ Testing (JUnit 5 + Mockito)
- `AuthorRepositoryTest` — @DataJpaTest integration tests
- `AuthorServiceTest` — Mockito unit tests for all service methods

---

## Running Tests
```bash
mvn test
```
