package com.example.movies_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.movies_api.entity.Genre;

public interface GenreRepository extends JpaRepository<Genre, Long> {
}
