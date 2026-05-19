package org.example.it211_session04_bai3.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/movies")
public class MovieController {
    static class Movie {
        private String id;
        private String title;
        private String genre;

        public Movie() {
        }

        public Movie(String id, String title, String genre) {
            this.id = id;
            this.title = title;
            this.genre = genre;
        }


        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getGenre() {
            return genre;
        }

        public void setGenre(String genre) {
            this.genre = genre;
        }
    }
    private static final List<Movie> movies = new ArrayList<>();

    static {
        movies.add(new Movie("M001", "Inception", "Sci-Fi"));
        movies.add(new Movie("M002", "The Godfather", "Crime"));
        movies.add(new Movie("M003", "Blade Runner", "Sci-Fi"));
        movies.add(new Movie("M004", "Parasite", "Thriller"));
    }
    @GetMapping("/{id}")
    public ResponseEntity<Movie> getMovieById(@PathVariable("id") String id) {
        Optional<Movie> found = movies.stream()
                .filter(m -> m.getId().equalsIgnoreCase(id))
                .findFirst();

        return found.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping
    public List<Movie> getMoviesByGenre(@RequestParam(value = "genre", required = false) String genre) {
        if (genre == null || genre.isBlank()) {
            return movies;
        }
        String lower = genre.toLowerCase();
        return movies.stream()
                .filter(m -> m.getGenre() != null && m.getGenre().toLowerCase().equals(lower))
                .collect(Collectors.toList());
    }
}