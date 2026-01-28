package com.example.movies_api.entity;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "actors")
public class Actor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long id;

    @NotBlank(message = "name must not be blank")
    @Size(min = 2, max = 80, message = "name length must be between 2 and 80")
    @Column(nullable = false)
    private String name;

    @NotNull(message = "birthDate must not be null")
    @Past(message = "birthDate must be in the past")
    @Column(name = "birth_date", nullable = false, columnDefinition = "TEXT")
    private LocalDate birthDate;

    @ManyToMany(mappedBy = "actors")
    @JsonIgnore
    private Set<Movie> movies = new HashSet<>();

    protected Actor() {
        // JPA
    }

    public Actor(String name, LocalDate birthDate) {
        setName(name);
        setBirthDate(birthDate);
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public Set<Movie> getMovies() {
        return movies;
    }

    @AssertTrue(message = "birthDate must be after 1800-01-01")
    @JsonIgnore
    public boolean isBirthDateAfter1800() {
        return birthDate == null || !birthDate.isBefore(LocalDate.of(1800, 1, 1));
    }
    public void setName(String name) {
        this.name = (name == null) ? null : name.trim();
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }
}
