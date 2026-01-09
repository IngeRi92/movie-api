package com.example.movies_api.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.movies_api.entity.Actor;

public interface ActorRepository extends JpaRepository<Actor, Long> {

    List<Actor> findByNameContainingIgnoreCaseOrderByNameAsc(String name);
}