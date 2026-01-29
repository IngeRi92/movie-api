DELETE FROM movie_actors;
DELETE FROM movie_genres;
DELETE FROM movies;
DELETE FROM actors;
DELETE FROM genres;

INSERT INTO genres (id, name) VALUES
(1,'Action'),
(2,'Drama'),
(3,'Comedy'),
(4,'Sci-Fi'),
(5,'Thriller');

INSERT INTO actors (id, name, birth_date) VALUES
(1,'Leonardo DiCaprio','1974-11-11'),
(2,'Brad Pitt','1963-12-18'),
(3,'Meryl Streep','1949-06-22'),
(4,'Tom Hanks','1956-07-09'),
(5,'Scarlett Johansson','1984-11-22'),
(6,'Christian Bale','1974-01-30'),
(7,'Natalie Portman','1981-06-09'),
(8,'Matt Damon','1970-10-08'),
(9,'Morgan Freeman','1937-06-01'),
(10,'Keanu Reeves','1964-09-02'),
(11,'Charlize Theron','1975-08-07'),
(12,'Denzel Washington','1954-12-28'),
(13,'Amy Adams','1974-08-20'),
(14,'Ryan Gosling','1980-11-12'),
(15,'Joaquin Phoenix','1974-10-28');

INSERT INTO movies (id, title, release_year, duration) VALUES
(1,'Gladiator',2000,155),
(2,'Training Day',2001,122),
(3,'Catch Me If You Can',2002,141),
(4,'The Matrix Reloaded',2003,138),
(5,'The Devil Wears Prada',2006,109),
(6,'The Departed',2006,151),
(7,'No Country for Old Men',2007,122),
(8,'The Dark Knight',2008,152),
(9,'Iron Man',2008,126),
(10,'The Hangover',2009,100),
(11,'Inception',2010,148),
(12,'Black Swan',2010,108),
(13,'Interstellar',2014,169),
(14,'Mad Max: Fury Road',2015,120),
(15,'The Big Short',2015,130),
(16,'Joker',2019,122),
(17,'Marriage Story',2019,137),
(18,'Dune: Part One',2021,155),
(19,'Everything Everywhere All at Once',2022,139),
(20,'Top Gun: Maverick',2022,130);

INSERT INTO movie_genres (movie_id, genre_id) VALUES
(1,1),(1,2),
(2,2),(2,5),
(3,2),(3,3),
(4,1),(4,4),
(5,2),(5,3),
(6,2),(6,5),
(7,2),(7,5),
(8,1),(8,5),
(9,1),(9,4),
(10,3),
(11,1),(11,4),(11,5),
(12,2),(12,5),
(13,2),(13,4),
(14,1),(14,5),
(15,2),(15,3),
(16,2),(16,5),
(17,2),
(18,1),(18,4),
(19,3),(19,4),
(20,1),(20,2);

INSERT INTO movie_actors (movie_id, actor_id) VALUES
(1,9),
(2,12),
(3,4),
(4,10),
(5,3),
(6,1),(6,8),
(7,2),
(8,6),(8,9),
(9,5),
(10,2),
(11,1),
(12,7),
(13,8),
(14,11),
(15,2),(15,6),(15,13),(15,14),
(16,15),
(17,5),
(18,8),
(19,13);