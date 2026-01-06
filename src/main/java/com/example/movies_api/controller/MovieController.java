package com.example.movies_api.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/movies")
public class MovieController {

    @GetMapping
    public Page<?> getAll(
            @RequestParam(required = false) String genre,
            @RequestParam(required = false) Integer year,
            @RequestParam(required = false) String actor,
            Pageable pageable
    ) {
        // TODO
        return Page.empty();
    }

    @GetMapping("/{movieId}")
    public Object getById(@PathVariable Long movieId) {
        // TODO
        return null;
    }

    @PostMapping
    public Object create(@RequestBody Object body) {
        // TODO
        return null;
    }

    @PutMapping("/{movieId}")
    public Object update(@PathVariable Long movieId, @RequestBody Object body) {
        // TODO
        return null;
    }

    @DeleteMapping("/{movieId}")
    public void delete(@PathVariable Long movieId) {
        // TODO
    }

    @GetMapping("/search")
    public Page<?> search(@RequestParam String title, Pageable pageable) {
        // TODO
        return Page.empty();
    }

    @GetMapping("/{movieId}/actors")
    public Object getActors(@PathVariable Long movieId) {
        // TODO
        return null;
    }

    @PostMapping("/{movieId}/actors/{actorId}")
    public void addActor(@PathVariable Long movieId, @PathVariable Long actorId) {
        // TODO
    }

    @DeleteMapping("/{movieId}/actors/{actorId}")
    public void removeActor(@PathVariable Long movieId, @PathVariable Long actorId) {
        // TODO
    }
}
