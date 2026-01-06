package com.example.movies_api.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/genres")
public class GenreController {

    @GetMapping
    public Page<?> getAll(Pageable pageable) {
        // TODO
        return Page.empty();
    }

    @GetMapping("/{genreId}")
    public Object getById(@PathVariable Long genreId) {
        // TODO
        return null;
    }

    @PostMapping
    public Object create(@RequestBody Object body) {
        // TODO
        return null;
    }

    @PutMapping("/{genreId}")
    public Object update(@PathVariable Long genreId, @RequestBody Object body) {
        // TODO
        return null;
    }

    @DeleteMapping("/{genreId}")
    public void delete(@PathVariable Long genreId) {
        // TODO
    }
}
