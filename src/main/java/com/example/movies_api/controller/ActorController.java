package com.example.movies_api.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/actors")
public class ActorController {

    @GetMapping
    public Page<?> getAll(
            @RequestParam(required = false) String name,
            Pageable pageable
    ) {
        // TODO
        return Page.empty();
    }

    @GetMapping("/{actorId}")
    public Object getById(@PathVariable Long actorId) {
        // TODO
        return null;
    }

    @PostMapping
    public Object create(@RequestBody Object body) {
        // TODO
        return null;
    }

    @PutMapping("/{actorId}")
    public Object update(@PathVariable Long actorId, @RequestBody Object body) {
        // TODO
        return null;
    }

    @DeleteMapping("/{actorId}")
    public void delete(@PathVariable Long actorId) {
        // TODO
    }
}
