package com.example.movies_api.config;

import java.time.LocalDate;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.example.movies_api.entity.Actor;
import com.example.movies_api.entity.Genre;
import com.example.movies_api.entity.Movie;
import com.example.movies_api.repository.ActorRepository;
import com.example.movies_api.repository.GenreRepository;
import com.example.movies_api.repository.MovieRepository;

@Component
public class DataSeeder implements CommandLineRunner {

    private final GenreRepository genreRepo;
    private final ActorRepository actorRepo;
    private final MovieRepository movieRepo;

    public DataSeeder(GenreRepository genreRepo, ActorRepository actorRepo, MovieRepository movieRepo) {
        this.genreRepo = genreRepo;
        this.actorRepo = actorRepo;
        this.movieRepo = movieRepo;
    }

    @Override
    @Transactional
    public void run(String... args) {

        //If there is already data in the DB, do nothing
        if (genreRepo.count() > 0 || actorRepo.count() > 0 || movieRepo.count() > 0) {
            return;
        }

        // Genres
        Genre g1 = genreRepo.save(new Genre("Action"));
        Genre g2 = genreRepo.save(new Genre("Drama"));
        Genre g3 = genreRepo.save(new Genre("Comedy"));
        Genre g4 = genreRepo.save(new Genre("Sci-Fi"));
        Genre g5 = genreRepo.save(new Genre("Thriller"));

        // Actors
        Actor a1 = actorRepo.save(new Actor("Leonardo DiCaprio", LocalDate.parse("1974-11-11")));
        Actor a2 = actorRepo.save(new Actor("Brad Pitt", LocalDate.parse("1963-12-18")));
        Actor a3 = actorRepo.save(new Actor("Meryl Streep", LocalDate.parse("1949-06-22")));
        Actor a4 = actorRepo.save(new Actor("Tom Hanks", LocalDate.parse("1956-07-09")));
        Actor a5 = actorRepo.save(new Actor("Scarlett Johansson", LocalDate.parse("1984-11-22")));
        Actor a6 = actorRepo.save(new Actor("Christian Bale", LocalDate.parse("1974-01-30")));
        Actor a7 = actorRepo.save(new Actor("Natalie Portman", LocalDate.parse("1981-06-09")));
        Actor a8 = actorRepo.save(new Actor("Matt Damon", LocalDate.parse("1970-10-08")));
        Actor a9 = actorRepo.save(new Actor("Morgan Freeman", LocalDate.parse("1937-06-01")));
        Actor a10 = actorRepo.save(new Actor("Keanu Reeves", LocalDate.parse("1964-09-02")));
        Actor a11 = actorRepo.save(new Actor("Charlize Theron", LocalDate.parse("1975-08-07")));
        Actor a12 = actorRepo.save(new Actor("Denzel Washington", LocalDate.parse("1954-12-28")));
        Actor a13 = actorRepo.save(new Actor("Amy Adams", LocalDate.parse("1974-08-20")));
        Actor a14 = actorRepo.save(new Actor("Ryan Gosling", LocalDate.parse("1980-11-12")));
        Actor a15 = actorRepo.save(new Actor("Joaquin Phoenix", LocalDate.parse("1974-10-28")));

        // Movies
        Movie m1 = movieRepo.save(new Movie("Gladiator", 2000, 155));
        Movie m2 = movieRepo.save(new Movie("Training Day", 2001, 122));
        Movie m3 = movieRepo.save(new Movie("Catch Me If You Can", 2002, 141));
        Movie m4 = movieRepo.save(new Movie("The Matrix Reloaded", 2003, 138));
        Movie m5 = movieRepo.save(new Movie("The Devil Wears Prada", 2006, 109));
        Movie m6 = movieRepo.save(new Movie("The Departed", 2006, 151));
        Movie m7 = movieRepo.save(new Movie("No Country for Old Men", 2007, 122));
        Movie m8 = movieRepo.save(new Movie("The Dark Knight", 2008, 152));
        Movie m9 = movieRepo.save(new Movie("Iron Man", 2008, 126));
        Movie m10 = movieRepo.save(new Movie("The Hangover", 2009, 100));
        Movie m11 = movieRepo.save(new Movie("Inception", 2010, 148));
        Movie m12 = movieRepo.save(new Movie("Black Swan", 2010, 108));
        Movie m13 = movieRepo.save(new Movie("Interstellar", 2014, 169));
        Movie m14 = movieRepo.save(new Movie("Mad Max: Fury Road", 2015, 120));
        Movie m15 = movieRepo.save(new Movie("The Big Short", 2015, 130));
        Movie m16 = movieRepo.save(new Movie("Joker", 2019, 122));
        Movie m17 = movieRepo.save(new Movie("Marriage Story", 2019, 137));
        Movie m18 = movieRepo.save(new Movie("Dune: Part One", 2021, 155));
        Movie m19 = movieRepo.save(new Movie("Everything Everywhere All at Once", 2022, 139));
        Movie m20 = movieRepo.save(new Movie("Top Gun: Maverick", 2022, 130));

        // Connections - Genres
        m1.addGenre(g1);
        m1.addGenre(g2);
        m2.addGenre(g2);
        m2.addGenre(g5);
        m3.addGenre(g2);
        m3.addGenre(g3);
        m4.addGenre(g1);
        m4.addGenre(g4);
        m5.addGenre(g2);
        m5.addGenre(g3);
        m6.addGenre(g2);
        m6.addGenre(g5);
        m7.addGenre(g2);
        m7.addGenre(g5);
        m8.addGenre(g1);
        m8.addGenre(g5);
        m9.addGenre(g1);
        m9.addGenre(g4);
        m10.addGenre(g3);
        m11.addGenre(g1);
        m11.addGenre(g4);
        m11.addGenre(g5);
        m12.addGenre(g2);
        m12.addGenre(g5);
        m13.addGenre(g2);
        m13.addGenre(g4);
        m14.addGenre(g1);
        m14.addGenre(g5);
        m15.addGenre(g2);
        m15.addGenre(g3);
        m16.addGenre(g2);
        m16.addGenre(g5);
        m17.addGenre(g2);
        m18.addGenre(g1);
        m18.addGenre(g4);
        m19.addGenre(g3);
        m19.addGenre(g4);
        m20.addGenre(g1);
        m20.addGenre(g2);

        // Connections - Actors
        m1.addActor(a9);
        m2.addActor(a12);
        m3.addActor(a4);
        m4.addActor(a10);
        m5.addActor(a3);
        m6.addActor(a1);
        m6.addActor(a8);
        m7.addActor(a2);
        m8.addActor(a6);
        m8.addActor(a9);
        m9.addActor(a5);
        m10.addActor(a2);
        m11.addActor(a1);
        m12.addActor(a7);
        m13.addActor(a8);
        m14.addActor(a11);
        m15.addActor(a2);
        m15.addActor(a6);
        m15.addActor(a13);
        m15.addActor(a14);
        m16.addActor(a15);
        m17.addActor(a5);
        m18.addActor(a8);
        m19.addActor(a13);

        movieRepo.saveAll(List.of(
                m1, m2, m3, m4, m5, m6, m7, m8, m9, m10,
                m11, m12, m13, m14, m15, m16, m17, m18, m19, m20
        ));
    }
}
