# Endpoint specification

Base path: `/api`

### Response format (pagination)

Endpoints that return paged results respond with a JSON object.
Actual items are inside `content`.

Example:
```json
{
  "content": [{ "id": 1 }],
  "totalElements": 20,
  "totalPages": 4,
  "number": 0,
  "size": 5
}
```

## Movies

### CRUD
- GET    `/api/movies`
  - filters: `genre`, `year`, `actor`
  - pagination: `page`, `size`
- GET    `/api/movies/{movieId}`
- POST   `/api/movies`
- PATCH  `/api/movies/{movieId}`
- DELETE `/api/movies/{movieId}`

### Search
- GET `/api/movies/search?title=...`
  - pagination: `page`, `size`

### Movie ↔ Actors
- GET    `/api/movies/{movieId}/actors`
- POST   `/api/movies/{movieId}/actors/{actorId}`
- DELETE `/api/movies/{movieId}/actors/{actorId}`

## Actors

### CRUD
- GET    `/api/actors`
  - filter: `name`
  - pagination: `page`, `size`
- GET    `/api/actors/{actorId}`
- POST   `/api/actors`
- PATCH  `/api/actors/{actorId}`
- DELETE `/api/actors/{actorId}`

#### Example: POST /api/actors

Request:
```json
{
  "name": "Cillian Murphy",
  "birthDate": "1976-05-25"
}
```

Response 201:
```json
{
  "id": 19,
  "name": "Cillian Murphy",
  "birthDate": "1976-05-25"
}
```

#### Example: PATCH /api/actors/{actorId}
//PATCH /api/actors/16
Request:
```json
{
  "name": "Cillian M."
}
```

Response 200:
```json
{
  "id": 16,
  "name": "Cillian M.",
  "birthDate": "1976-05-25"
}
```

#### Example: GET /api/actors?page=0&size=2

Response 200:
```json
{
  "content": [
    {
      "id": 1,
      "name": "Leonardo DiCaprio",
      "birthDate": "1974-11-11"
    },
    {
      "id": 2,
      "name": "Brad Pitt",
      "birthDate": "1963-12-18"
    }
  ],
  "number": 0,
  "size": 2,
  "totalElements": 17,
  "totalPages": 9
}
```

## Genres

### CRUD
- GET    `/api/genres`
  - pagination: `page`, `size`
- GET    `/api/genres/{genreId}`
- POST   `/api/genres`
- PATCH  `/api/genres/{genreId}`
- DELETE `/api/genres/{genreId}`
