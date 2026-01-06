# Endpoint specification

Base path: `/api`

## Movies

### CRUD
- GET    `/api/movies`
  - filters: `genre`, `year`, `actor`
  - pagination: `page`, `size`
- GET    `/api/movies/{movieId}`
- POST   `/api/movies`
- PUT    `/api/movies/{movieId}`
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
- PUT    `/api/actors/{actorId}`
- DELETE `/api/actors/{actorId}`

## Genres

### CRUD
- GET    `/api/genres`
  - pagination: `page`, `size`
- GET    `/api/genres/{genreId}`
- POST   `/api/genres`
- PUT    `/api/genres/{genreId}`
- DELETE `/api/genres/{genreId}`
