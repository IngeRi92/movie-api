package com.example.movies_api.service;

import java.util.Set;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.movies_api.entity.Actor;
import com.example.movies_api.entity.Genre;
import com.example.movies_api.entity.Movie;
import com.example.movies_api.exception.BadRequestException;
import com.example.movies_api.exception.ResourceNotFoundException;
import com.example.movies_api.repository.ActorRepository;
import com.example.movies_api.repository.GenreRepository;
import com.example.movies_api.repository.MovieRepository;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Service
public class MovieService {

    private final MovieRepository movieRepository;
    private final ActorRepository actorRepository;
    private final GenreRepository genreRepository;

    public MovieService(MovieRepository movieRepository, ActorRepository actorRepository, GenreRepository genreRepository) {
        this.movieRepository = movieRepository;
        this.actorRepository = actorRepository;
        this.genreRepository = genreRepository;
    }

    @Transactional
    public Movie create(MovieCreateRequest request) {
        Movie movie = new Movie(request.title(), request.releaseYear(), request.duration());

        if (request.genreIds() != null && !request.genreIds().isEmpty()) {
            for (Long genreId : request.genreIds()) {
                Genre genre = genreRepository.findById(genreId)
                        .orElseThrow(() -> new ResourceNotFoundException("Genre not found with id " + genreId));
                movie.addGenre(genre);
            }
        }

        if (request.actorIds() != null && !request.actorIds().isEmpty()) {
            for (Long actorId : request.actorIds()) {
                Actor actor = actorRepository.findById(actorId)
                        .orElseThrow(() -> new ResourceNotFoundException("Actor not found with id " + actorId));
                movie.addActor(actor);
            }
        }

        return movieRepository.save(movie);
    }

    public Page<Movie> getAll(Pageable pageable) {
        return movieRepository.findAll(pageable);
    }

    public Page<Movie> getAllFiltered(Long genreId, Integer year, Long actorId, Pageable pageable) {

        int filters = 0;
        if (genreId != null) {
            filters++;
        }
        if (year != null) {
            filters++;
        }
        if (actorId != null) {
            filters++;
        }

        if (filters > 1) {
            throw new BadRequestException(
                    "Use only one filter at a time: genre, year, or actor."
            );
        }

        if (genreId != null) {
            if (!genreRepository.existsById(genreId)) {
                throw new ResourceNotFoundException("Genre not found with id " + genreId);
            }
            return getByGenre(genreId, pageable);
        }

        if (year != null) {
            if (year < 1888) {
                throw new BadRequestException("Invalid year. Use a realistic release year.");
            }
            return getByReleaseYear(year, pageable);
        }

        if (actorId != null) {
            if (!actorRepository.existsById(actorId)) {
                throw new ResourceNotFoundException("Actor not found with id " + actorId);
            }
            return getByActor(actorId, pageable);
        }

        return getAll(pageable);
    }

    public Movie getById(Long id) {
        return movieRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found with id: " + id));
    }

    public Page<Movie> getByGenre(Long genreId, Pageable pageable) {
        return movieRepository.findDistinctByGenres_Id(genreId, pageable);
    }

    public Page<Movie> getByReleaseYear(Integer year, Pageable pageable) {
        return movieRepository.findByReleaseYear(year, pageable);
    }

    public Page<Movie> getByActor(Long actorId, Pageable pageable) {
        return movieRepository.findDistinctByActorId(actorId, pageable);
    }

    public Page<Movie> searchByTitle(String title, Pageable pageable) {
        if (title == null || title.isBlank()) {
            throw new BadRequestException("Query parameter 'title' is required.");
        }
        return movieRepository.findByTitleContainingIgnoreCase(title.trim(), pageable);
    }

    @Transactional
    public Movie patch(Long id, MoviePatchRequest patch) {
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found with id " + id));
        if (patch.title() != null) {
            movie.setTitle(patch.title());
        }
        if (patch.releaseYear() != null) {
            movie.setReleaseYear(patch.releaseYear());
        }
        if (patch.duration() != null) {
            movie.setDuration(patch.duration());
        }
        if (patch.genreIds() != null) {
            for (var g : Set.copyOf(movie.getGenres())) {
                movie.removeGenre(g);
            }
            for (Long gid : patch.genreIds()) {
                Genre g = genreRepository.findById(gid)
                        .orElseThrow(() -> new ResourceNotFoundException("Genre not found with id " + gid));
                movie.addGenre(g);
            }
        }
        if (patch.actorIds() != null) {
            for (var a : Set.copyOf(movie.getActors())) {
                movie.removeActor(a);
            }
            for (Long aid : patch.actorIds()) {
                Actor a = actorRepository.findById(aid)
                        .orElseThrow(() -> new ResourceNotFoundException("Actor not found with id " + aid));
                movie.addActor(a);
            }
        }
        return movieRepository.save(movie);
    }

    public Set<Actor> getActors(Long movieId) {
        Movie movie = getById(movieId);
        return movie.getActors();
    }

    public void addActor(Long movieId, Long actorId) {
        Movie movie = getById(movieId);
        Actor actor = actorRepository.findById(actorId)
                .orElseThrow(() -> new ResourceNotFoundException("Actor not found with id " + actorId));
        movie.getActors().add(actor);
        movieRepository.save(movie);
    }

    public void removeActor(Long movieId, Long actorId) {
        Movie movie = getById(movieId);
        Actor actor = actorRepository.findById(actorId)
                .orElseThrow(() -> new ResourceNotFoundException("Actor not found with id: " + actorId));
        movie.getActors().remove(actor);
        movieRepository.save(movie);
    }

    @Transactional
    public void delete(Long id, boolean force) {
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found with id " + id));
        int genreCount = movie.getGenres().size();
        int actorCount = movie.getActors().size();
        if (!force && (genreCount > 0 || actorCount > 0)) {
            String genreWord = (genreCount == 1) ? "genre" : "genres";
            String actorWord = (actorCount == 1) ? "actor" : "actors";

            throw new BadRequestException(
                "Cannot delete movie '" + movie.getTitle() + "' because it has "
                + genreCount + " associated " + genreWord + " and "
                + actorCount + " associated " + actorWord
                + ". Use ?force=true to detach relations and delete."
            );
        }
        if (force) {
            for (var g : Set.copyOf(movie.getGenres())) {
                movie.removeGenre(g);
            }
            for (var a : Set.copyOf(movie.getActors())) {
                movie.removeActor(a);
            }
            movieRepository.save(movie);
        }
        movieRepository.delete(movie);
    }

    public record MoviePatchRequest(
            @Size(max = 200) String title,
            @Min(1) Integer releaseYear,
            @Min(1) Integer duration,
            Set<Long> genreIds,
            Set<Long> actorIds
            ) {

    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record MovieCreateRequest(
            @NotBlank
            @Size(max = 200)
            String title,
            @NotNull
            @Min(1)
            Integer releaseYear,
            @NotNull
            @Min(1)
            Integer duration,
            java.util.List<Long> actorIds,
            java.util.List<Long> genreIds
            ) {

    }

}
