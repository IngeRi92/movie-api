package com.example.movies_api.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.movies_api.entity.Actor;

public interface ActorRepository extends JpaRepository<Actor, Long> {

    Page<Actor> findByNameContainingIgnoreCaseOrderByNameAsc(String name, Pageable pageable);
}
