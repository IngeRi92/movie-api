package com.example.movies_api.service;

import com.example.movies_api.entity.Actor;
import com.example.movies_api.entity.Movie;
import com.example.movies_api.exception.ResourceNotFoundException;
import com.example.movies_api.repository.ActorRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

@Service
public class ActorService {

    private final ActorRepository actorRepository;

    public ActorService(ActorRepository actorRepository) {
        this.actorRepository = actorRepository;
    }

    public List<Actor> getAll() {
        return actorRepository.findAll();
    }

    public Actor getById(Long id) {
        return actorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Actor not found: " + id));
    }

    public List<Actor> searchByName(String name) {
        return actorRepository.findByNameContainingIgnoreCase(name);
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

    public void delete(Long id) {
        Actor existing = getById(id);
        actorRepository.delete(existing);
    }
}