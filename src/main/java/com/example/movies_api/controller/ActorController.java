package com.example.movies_api.controller;

import java.util.Set;
import java.net.URI;
import java.time.LocalDate;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.movies_api.entity.Actor;
import com.example.movies_api.entity.Movie;
import com.example.movies_api.service.ActorService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;

@RestController
@RequestMapping("/api/actors")
public class ActorController {

    private final ActorService actorService;

    public ActorController(ActorService actorService) {
        this.actorService = actorService;
    }

    // GET /api/actors?name=
    @GetMapping
    public Page<Actor> getAll(@RequestParam(required = false) String name, @RequestParam(defaultValue = "0") int page,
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
        return actorService.searchByName(name, pageable);
    }

    // GET /api/actors/{id}
    @GetMapping("/{actorId}")
    public Actor getById(@PathVariable Long actorId) {
        return actorService.getById(actorId);
    }

    // POST /api/actors
    @PostMapping
    public ResponseEntity<Actor> create(@Valid @RequestBody Actor body) {
        Actor created = actorService.create(body);
        return ResponseEntity
                .created(URI.create("/api/actors/" + created.getId()))
                .body(created);
    }

    // PATCH /api/actors/{id}
    @PatchMapping("/{actorId}")
    public Actor patch(@PathVariable Long actorId, @Valid @RequestBody ActorPatchRequest actor) {
        return actorService.patch(actorId, actor.name(), actor.birthDate());
    }

    // DELETE /api/actors/{id}
    @DeleteMapping("/{actorId}")
    public ResponseEntity<Void> delete(
            @PathVariable Long actorId,
            @RequestParam(defaultValue = "false") boolean force) {
        actorService.delete(actorId, force);
        return ResponseEntity.noContent().build();
    }

    // GET /api/actors/{id}/movies  (sinu ActorService.getMoviesForActor)
    @GetMapping("/{actorId}/movies")
    public Set<Movie> getMoviesForActor(@PathVariable Long actorId) {
        return actorService.getMoviesForActor(actorId);
    }

    public record ActorPatchRequest(
            @Size(min = 2, max = 80) String name,
            @Past LocalDate birthDate
            ) {

    }

}
