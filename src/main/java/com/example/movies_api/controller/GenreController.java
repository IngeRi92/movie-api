package com.example.movies_api.controller;

import java.net.URI;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.movies_api.entity.Genre;
import com.example.movies_api.service.GenreService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@RestController
@RequestMapping("/api/genres")
public class GenreController {

    private final GenreService genreService;

    public GenreController(GenreService genreService) {
        this.genreService = genreService;
    }

    @GetMapping
    public Page<Genre> getAll(@RequestParam(defaultValue = "0") int page,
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
        return genreService.getAll(pageable);
    }

    @GetMapping("/{genreId}")
    public Genre getById(@PathVariable Long genreId) {
        return genreService.getById(genreId);
    }

    @PostMapping
    public ResponseEntity<Genre> create(@Valid @RequestBody Genre body) {
        Genre created = genreService.create(body);

        return ResponseEntity
                .created(URI.create("/api/genres/" + created.getId()))
                .body(created);
    }

    @PatchMapping("/{genreId}")
    public Genre patch(@PathVariable Long genreId, @Valid @RequestBody GenrePatchRequest body) {
        return genreService.patchName(genreId, body.name());
    }

    @DeleteMapping("/{genreId}")
    public ResponseEntity<Void> delete(@PathVariable Long genreId,
            @RequestParam(defaultValue = "false") boolean force) {
        genreService.delete(genreId, force);
        return ResponseEntity.noContent().build();
    }

    public record GenrePatchRequest(
            @NotBlank
            @Size(min = 2, max = 80)
            String name
            ) {

    }

}
