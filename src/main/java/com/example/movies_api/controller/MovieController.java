package com.example.movies_api.controller;

import java.net.URI;
import java.util.Set;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.movies_api.entity.Actor;
import com.example.movies_api.entity.Movie;
import com.example.movies_api.service.MovieService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/movies")
public class MovieController {

    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    @GetMapping
    public Page<Movie> getAll(
            @RequestParam(required = false) Long genre,
            @RequestParam(required = false) Integer year,
            @RequestParam(required = false) Long actor,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {

        if (page < 0) {
            throw new IllegalArgumentException("Page number cannot be negative");
        }
        if (size < 1) {
            throw new IllegalArgumentException("Page size must be at least 1");
        }
        if (size > 1000) {
            throw new IllegalArgumentException("Page size cannot exceed 1000");
        }

        Pageable pageable = PageRequest.of(page, size);
        return movieService.getAllFiltered(genre, year, actor, pageable);
    }

    @GetMapping("/{movieId}")
    public Movie getById(@PathVariable Long movieId) {
        return movieService.getById(movieId);
    }

    @PostMapping
    public ResponseEntity<Movie> create(@Valid @RequestBody MovieService.MovieCreateRequest body) {
        Movie created = movieService.create(body);
        return ResponseEntity
                .created(URI.create("/api/movies/" + created.getId()))
                .body(created);
    }

    @PatchMapping("/{movieId}")
    public Movie patch(
            @PathVariable Long movieId,
            @Valid @RequestBody MovieService.MoviePatchRequest body) {
        return movieService.patch(movieId, body);
    }

    @GetMapping("/search")
    public Page<Movie> search(@RequestParam String title, @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {

        if (page < 0) {
            throw new IllegalArgumentException("Page number cannot be negative");
        }
        if (size < 1) {
            throw new IllegalArgumentException("Page size must be at least 1");
        }
        if (size > 1000) {
            throw new IllegalArgumentException("Page size cannot exceed 1000");
        }

        Pageable pageable = PageRequest.of(page, size);
        return movieService.searchByTitle(title, pageable);
    }

    @GetMapping("/{movieId}/actors")
    public Set<Actor> getActors(@PathVariable Long movieId) {
        return movieService.getActors(movieId);
    }

    @PostMapping("/{movieId}/actors/{actorId}")
    public void addActor(@PathVariable Long movieId, @PathVariable Long actorId) {
        movieService.addActor(movieId, actorId);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id,
            @RequestParam(defaultValue = "false") boolean force) {
        movieService.delete(id, force);
        return ResponseEntity.noContent().build();
    }
}
