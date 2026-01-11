package com.example.movies_api.controller;

import java.util.Set;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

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
            Pageable pageable
    ) {
        return movieService.getAllFiltered(genre, year, actor, pageable);
    }

    @GetMapping("/{movieId}")
    public Movie getById(@PathVariable Long movieId) {
        return movieService.getById(movieId);
    }

    @PostMapping
    public Movie create(@Valid @RequestBody Movie body) {
        return movieService.create(body);
    }

    @PatchMapping("/{movieId}")
    public Movie patch(
            @PathVariable Long movieId,
            @Valid @RequestBody MovieService.MoviePatchRequest body
    ) {
        return movieService.patch(movieId, body);
    }

    @DeleteMapping("/{movieId}")
    public void delete(@PathVariable Long movieId) {
        movieService.delete(movieId);
    }

    @GetMapping("/search")
    public Page<Movie> search(@RequestParam String title, Pageable pageable) {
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

    @DeleteMapping("/{movieId}/actors/{actorId}")
    public void removeActor(@PathVariable Long movieId, @PathVariable Long actorId) {
        movieService.removeActor(movieId, actorId);
    }
}
