package com.example.movie;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.List;

@ApplicationScoped
public class MovieRepository implements PanacheRepository<Movie> {

    public Movie findByMovieId(String movieId) {
        return find("id", movieId).firstResult();
    }

    public List<Movie> findAllMovies() {
        return listAll();
    }

    public Movie createMovie(String movieId, String title, String director, int year, String genre) {
        Movie movie = new Movie(movieId, title, director, year, genre);
        persist(movie);
        return movie;
    }
}