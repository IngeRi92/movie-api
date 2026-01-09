package com.example.movies_api.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.movies_api.entity.Movie;
import com.example.movies_api.repository.MovieRepository;

@Service
public class MovieService {
    
    private final MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository){
        this.movieRepository=movieRepository;
    }

    public Movie create(Movie movie){
        return movieRepository.save(movie);
    }

    public Page<Movie> getAll(Pageable pageable){
        return movieRepository.findAll(pageable);
    }

    public Movie getById(Long id){
        return movieRepository.findById(id)
                            .orElseThrow(()->new IllegalArgumentException("Movie not fount with id "+id));
    }

    public Page<Movie> getByGenre(Long genreId, Pageable pageable){
        return movieRepository.findDistinctByGenre_Id(genreId, pageable);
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

    public void delete(Long id, boolean force){
        Movie existing = getById(id);
        movieRepository.delete(existing);
    }

    public record MoviePatchRequest(String title, Integer releaseYear, Integer duration){

    }
}
