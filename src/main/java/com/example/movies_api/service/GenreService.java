package com.example.movies_api.service;

import java.util.Set;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.movies_api.entity.Genre;
import com.example.movies_api.exception.BadRequestException;
import com.example.movies_api.exception.ResourceNotFoundException;
import com.example.movies_api.repository.GenreRepository;

@Service
public class GenreService {

    private final GenreRepository genreRepository;

    public GenreService(GenreRepository genreRepository) {
        this.genreRepository = genreRepository;
    }

    public Page<Genre> getAll(Pageable pageable) {
        return genreRepository.findAll(pageable);
    }

    public Genre getById(Long id) {
        return genreRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Genre not found: " + id));
    }

    public Genre create(Genre genre) {
        return genreRepository.save(genre);
    }

    public Genre update(Long id, Genre updated) {
        Genre existing = getById(id);
        existing.setName(updated.getName());
        return genreRepository.save(existing);
    }

    public Genre patchName(Long id, String name) {
        if (name == null) {
            throw new IllegalArgumentException("name must not be null");
        }
        Genre existing = getById(id);
        existing.setName(name);
        return genreRepository.save(existing);
    }

    @Transactional
    public void delete(Long id, boolean force) {
        Genre genre = genreRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Genre not found with id " + id));
        int movieCount = genre.getMovies().size();
        if (!force && movieCount > 0) {
            String movieWord = (movieCount == 1) ? "movie" : "movies";
            throw new BadRequestException(
                 "Cannot delete genre " + genre.getName()
                + " because it has " + movieCount
                + " associated " + movieWord + "."
             );
        }
        if (force) {
            for (var m : Set.copyOf(genre.getMovies())) {
                m.removeGenre(genre);
            }
        }
        genreRepository.delete(genre);
    }
}
