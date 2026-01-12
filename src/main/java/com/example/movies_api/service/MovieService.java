package com.example.movies_api.service;

import java.util.Set;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import com.example.movies_api.entity.Actor;
import com.example.movies_api.entity.Genre;
import com.example.movies_api.entity.Movie;
import com.example.movies_api.exception.ResourceNotFoundException;
import com.example.movies_api.repository.ActorRepository;
import com.example.movies_api.repository.GenreRepository;
import com.example.movies_api.repository.MovieRepository;
import com.example.movies_api.exception.BadRequestException;

@Service
public class MovieService {
    
    private final MovieRepository movieRepository;
    private final ActorRepository actorRepository;
    private final GenreRepository genreRepository;

    public MovieService(MovieRepository movieRepository, ActorRepository actorRepository, GenreRepository genreRepository){
        this.movieRepository = movieRepository;
        this.actorRepository = actorRepository;
        this.genreRepository = genreRepository;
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

    @Transactional
    public Movie patch(Long id, MoviePatchRequest patch){
        Movie movie = movieRepository.findById(id)
                                    .orElseThrow(()->new ResourceNotFoundException("Movie not found with id " +id));
        if(patch.title() !=null){
            movie.setTitle(patch.title());
        }
        if (patch.releaseYear() != null){
            movie.setReleaseYear(patch.releaseYear());
        }
        if(patch.duration() != null){
            movie.setDuration(patch.duration());
        }
        if (patch.genreIds() != null){
            for(var g: Set.copyOf(movie.getGenres())){
                movie.removeGenre(g);
            }
            for(Long gid: patch.genreIds()){
                Genre g = genreRepository.findById(gid)
                                        .orElseThrow(()->new ResourceNotFoundException("Genre not found with id " + gid));
                movie.addGenre(g);                        
            }
        }
        if (patch.actorIds()!=null){
            for (var a : Set.copyOf(movie.getActors())){
                movie.removeActor(a);
            }
            for(Long aid :patch.actorIds()){
                Actor a = actorRepository.findById(aid)
                                        .orElseThrow(()-> new ResourceNotFoundException("Actor not found with id " +aid));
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

    @Transactional
    public void delete(Long id, boolean force){
        Movie movie = movieRepository.findById(id)
                                    .orElseThrow(()-> new ResourceNotFoundException("Movie not found with id " +id));
        int genreCount = movie.getGenres().size();
        int actorCount = movie.getActors().size();
        if(!force && (genreCount>0 ||actorCount>0)){
            throw new BadRequestException(
                "Cannot delete movie " + movie.getTitle() + " because it has"
                + genreCount + " asociated genres and " + actorCount + " associated actors."
            );
        }
        if(force){
            for(var g: Set.copyOf(movie.getGenres())){
                movie.removeGenre(g);
            }
            for(var a: Set.copyOf(movie.getActors())){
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
    ){}

}
