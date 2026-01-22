# Movie Database API

Movie Database API is a RESTful backend application built with Spring Boot and Spring Data JPA.
The application allows managing movies, genres, and actors, including their relationships.

The API supports CRUD operations, filtering, searching, pagination, validation, and controlled deletion.
The application uses SQLite as the database and includes sample data.

---

## Technologies

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- SQLite
- Maven

---

## Domain model

### Entities

Genre
- id
- name

Movie
- id
- title
- releaseYear
- duration

Actor
- id
- name
- birthDate (ISO 8601 format: YYYY-MM-DD)

### Relationships

- Movie ↔ Genre (Many-to-Many)
- Movie ↔ Actor (Many-to-Many)

---

## Database

Database file:
```
movies.db
```

Configuration file:
```
src/main/resources/application.properties
```

Sample data:
```
src/main/resources/data.sql
```

---

## How to run the application

### Requirements
- Java 21
- Terminal or VS Code terminal

### Start the application

Open a terminal in the project root directory (where `pom.xml` is located).

Linux / macOS:
```bash
./mvnw spring-boot:run
```

Windows:
```bash
mvnw.cmd spring-boot:run
```

When the application starts, the API is available at:
```
http://localhost:8080
```

### Stop the application

Press:
```
CTRL + C
```
in the terminal.

---

## API endpoints

Genres:
- POST /api/genres
- GET /api/genres
- GET /api/genres/{id}
- PATCH /api/genres/{id}
- DELETE /api/genres/{id}
- DELETE /api/genres/{id}?force=true

Actors:
- POST /api/actors
- GET /api/actors
- GET /api/actors/{id}
- PATCH /api/actors/{id}
- DELETE /api/actors/{id}
- DELETE /api/actors/{id}?force=true

Movies:
- POST /api/movies
- GET /api/movies
- GET /api/movies/{id}
- PATCH /api/movies/{id}
- DELETE /api/movies/{id}
- DELETE /api/movies/{id}?force=true

Filtering:
- GET /api/movies?genre=1
- GET /api/movies?year=2010
- GET /api/movies?actor=5

Search:
- GET /api/movies/search?title=matrix

Pagination:
- GET /api/movies?page=0&size=10

---

## Testing

The API has been tested using Postman.
The Postman collection is located in the `postman` directory.

---

## Bonus: Simple Frontend View (Optional)

As a small bonus feature, the project includes a very simple frontend view to visualize the data stored in the database.
A static HTML page is provided under: src/main/resources/static/index.html
When the application is running (mvnw spring-boot:run), this page can be accessed in a browser at: http://localhost:8080/

Notes: 
- This frontend is intentionally simple and framework-free.
- It does not affect or modify the default API behavior in any way.
- Frontend development is not a core part of this assignment and will be covered separately in later coursework.