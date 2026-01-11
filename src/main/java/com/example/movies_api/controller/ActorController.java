package com.example.movies_api.controller;

import java.util.Set;

import java.time.LocalDate;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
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
    public Page<Actor> getAll(@RequestParam(required = false) String name, Pageable pageable) {
        return actorService.searchByName(name, pageable);
    }

    // GET /api/actors/{id}
    @GetMapping("/{actorId}")
    public Actor getById(@PathVariable Long actorId) {
        return actorService.getById(actorId);
    }

    // POST /api/actors
    @PostMapping
    public Actor create(@Valid @RequestBody Actor actor) {
        return actorService.create(actor);
    }

    // PATCH /api/actors/{id}
    @PatchMapping("/{actorId}")
    public Actor patch(@PathVariable Long actorId, @Valid @RequestBody ActorPatchRequest actor) {
        return actorService.patch(actorId, actor.name(), actor.birthDate());
    }

    // DELETE /api/actors/{id}
    @DeleteMapping("/{actorId}")
    public void delete(@PathVariable Long actorId) {
        actorService.delete(actorId);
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
