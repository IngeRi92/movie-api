package com.example.movies_api.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import com.example.movies_api.entity.Genre;
import com.example.movies_api.service.GenreService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/genres")
public class GenreController {

    private final GenreService genreService;

    public GenreController(GenreService genreService) {
        this.genreService = genreService;
    }

    @GetMapping
    public Page<Genre> getAll(Pageable pageable) {
        return genreService.getAll(pageable);
    }

    @GetMapping("/{genreId}")
    public Genre getById(@PathVariable Long genreId) {
        return genreService.getById(genreId);
    }

    @PostMapping
    public Genre create(@Valid @RequestBody Genre body) {
        return genreService.create(body);
    }

    @PutMapping("/{genreId}")
    public Genre update(@PathVariable Long genreId, @Valid @RequestBody Genre body) {
        return genreService.update(genreId, body);
    }

    @DeleteMapping("/{genreId}")
    public void delete(@PathVariable Long genreId) {
        genreService.delete(genreId);
    }

}
