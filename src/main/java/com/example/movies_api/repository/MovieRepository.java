package com.example.movies_api.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.movies_api.entity.Movie;

public interface MovieRepository extends JpaRepository<Movie, Long> {

    Page<Movie> findDistinctByGenres_Id(Long genreId, Pageable pageable);
    Page<Movie> findByReleaseYear (Integer releaseYear, Pageable pageable);
    @Query("select distinct m from Movie m join m.actors a where a.id = :actorId")
    Page<Movie> findDistinctByActorId(@Param("actorId") Long actorId, Pageable pageable);
    Page<Movie> findByTitleContainingIgnoreCase (String title, Pageable pageable);
    
}
