package com.example.movies_api.service;

import java.util.Set;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import com.example.movies_api.entity.Actor;
import com.example.movies_api.entity.Movie;
import com.example.movies_api.exception.ResourceNotFoundException;
import com.example.movies_api.repository.ActorRepository;
import com.example.movies_api.repository.MovieRepository;

@Service
public class MovieService {
    
    private final MovieRepository movieRepository;
    private final ActorRepository actorRepository;

    public MovieService(MovieRepository movieRepository, ActorRepository actorRepository){
        this.movieRepository = movieRepository;
        this.actorRepository = actorRepository;
    }

    public Movie create(Movie movie){
        return movieRepository.save(movie);
    }

    public Page<Movie> getAll(Pageable pageable){
        return movieRepository.findAll(pageable);
    }

    public Page<Movie> getAllFiltered(Long genreId, Integer year, Long actorId, Pageable pageable) {
        if (genreId != null) {
            return getByGenre(genreId, pageable);
        }
        if (year != null) {
            return getByReleaseYear(year, pageable);
        }
        if (actorId != null) {
            return getByActor(actorId, pageable);
        }
        return getAll(pageable);
    }

    public Movie getById(Long id){
        return movieRepository.findById(id)
                            .orElseThrow(() -> new ResourceNotFoundException("Movie not found: " + id));
    }

    public Page<Movie> getByGenre(Long genreId, Pageable pageable){
        return movieRepository.findDistinctByGenres_Id(genreId, pageable);
    }

    public Page<Movie> getByReleaseYear(Integer year, Pageable pageable){
        return movieRepository.findByReleaseYear(year, pageable);
    }

    public Page<Movie> getByActor(Long actorId, Pageable pageable){
        return movieRepository.findDistinctByActorId(actorId, pageable);
    }

    public Page<Movie> searchByTitle(String title, Pageable pageable){
        return movieRepository.findByTitleContainingIgnoreCase(title, pageable);
    }

    public Movie update(Long id, Movie updated) {
        Movie existing = getById(id);
        existing.setTitle(updated.getTitle());
        existing.setReleaseYear(updated.getReleaseYear());
        existing.setDuration(updated.getDuration());
        return movieRepository.save(existing);
    }

    public Movie patch(Long id, MoviePatchRequest patch){
        Movie existing = getById(id);
        if(patch.title() !=null){
            existing.setTitle(patch.title());
        }
        if (patch.releaseYear() != null){
            existing.setReleaseYear(patch.releaseYear());
        }
        if(patch.duration() != null){
            existing.setDuration(patch.duration());
        }
        return movieRepository.save(existing);
    }

    public Set<Actor> getActors(Long movieId) {
        Movie movie = getById(movieId);
        return movie.getActors();
    }

    public void addActor(Long movieId, Long actorId) {
        Movie movie = getById(movieId);
        Actor actor = actorRepository.findById(actorId)
                .orElseThrow(() -> new ResourceNotFoundException("Actor not found: " + actorId));
        movie.getActors().add(actor);
        movieRepository.save(movie);
    }

    public void removeActor(Long movieId, Long actorId) {
        Movie movie = getById(movieId);
        Actor actor = actorRepository.findById(actorId)
                .orElseThrow(() -> new ResourceNotFoundException("Actor not found: " + actorId));
        movie.getActors().remove(actor);
        movieRepository.save(movie);
    }

    public void delete(Long id, boolean force){
        Movie existing = getById(id);
        movieRepository.delete(existing);
    }

    public record MoviePatchRequest(
            @Size(max = 200) String title,
            @Min(1) Integer releaseYear,
            @Min(1) Integer duration
    ){

    }

}
