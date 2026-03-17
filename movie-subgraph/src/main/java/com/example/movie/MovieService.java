package com.example.movie;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.util.List;

@ApplicationScoped
public class MovieService {

    @Inject
    MovieRepository movieRepository;

    public List<Movie> findAll() {
        return movieRepository.findAllMovies();
    }

    public Movie findById(String id) {
        return movieRepository.findByMovieId(id);
    }

    @Transactional
    public Movie create(String id, String title, String director, int year, String genre) {
        return movieRepository.createMovie(id, title, director, year, genre);
    }

    @Transactional
    public Movie update(String id, String title, String director, int year, String genre) {
        Movie movie = findById(id);
        if (movie != null) {
            movie.title = title;
            movie.director = director;
            movie.year = year;
            movie.genre = genre;
            movieRepository.persist(movie);
        }
        return movie;
    }

    @Transactional
    public boolean delete(String id) {
        Movie movie = findById(id);
        if (movie != null) {
            movieRepository.delete(movie);
            return true;
        }
        return false;
    }

    @Transactional
    public void initializeData() {
        if (movieRepository.count() == 0) {
            create("1", "The Shawshank Redemption", "Frank Darabont", 1994, "Drama");
            create("2", "The Godfather", "Francis Ford Coppola", 1972, "Crime");
            create("3", "The Dark Knight", "Christopher Nolan", 2008, "Action");
            create("4", "Pulp Fiction", "Quentin Tarantino", 1994, "Crime");
            create("5", "Inception", "Christopher Nolan", 2010, "Sci-Fi");
            create("6", "Fight Club", "David Fincher", 1999, "Drama");
            create("7", "The Matrix", "The Wachowskis", 1999, "Sci-Fi");
        }
    }
}