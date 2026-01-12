package com.example.movies_api.service;

import java.time.LocalDate;
import java.util.Set;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.movies_api.entity.Actor;
import com.example.movies_api.entity.Movie;
import com.example.movies_api.exception.ResourceNotFoundException;
import com.example.movies_api.repository.ActorRepository;

@Service
public class ActorService {

    private final ActorRepository actorRepository;

    public ActorService(ActorRepository actorRepository) {
        this.actorRepository = actorRepository;
    }

    public Page<Actor> getAll(Pageable pageable) {
        return actorRepository.findAll(pageable);
    }

    public Actor getById(Long id) {
        return actorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Actor not found: " + id));
    }

    public Page<Actor> searchByName(String name, Pageable pageable) {
        if (name == null || name.trim().isEmpty()) {
            return actorRepository.findAll(pageable);
        }
        return actorRepository.findByNameContainingIgnoreCaseOrderByNameAsc(name.trim(), pageable);
    }

    public Actor create(Actor actor) {
        return actorRepository.save(actor);
    }

    public Actor update(Long id, Actor updated) {
        Actor existing = getById(id);
        existing.setName(updated.getName());
        existing.setBirthDate(updated.getBirthDate());
        return actorRepository.save(existing);
    }

    public Actor patch(Long id, String name, LocalDate birthDate) {
        Actor existing = getById(id);
        if (name != null) existing.setName(name);
        if (birthDate != null) existing.setBirthDate(birthDate);
        return actorRepository.save(existing);
    }

    public Set<Movie> getMoviesForActor(Long actorId) {
        Actor actor = getById(actorId);
        return actor.getMovies();
    }

    public void delete(Long id, boolean force) {
        Actor existing = getById(id);
        actorRepository.delete(existing);
    }
}
