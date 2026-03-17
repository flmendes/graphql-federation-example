package com.example.review;

import io.smallrye.graphql.api.federation.FieldSet;
import io.smallrye.graphql.api.federation.Key;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity
@Table(name = "reviews")
@Key(fields = @FieldSet("id"))
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(name = "rating")
    public int rating;
    
    @Column(name = "comment")
    public String comment;
    
    @Column(name = "movie_id")
    public String movieId;
    
    @Column(name = "user_id")
    public String userId;

    public Review() {
    }

    public Review(int rating, String comment, String movieId, String userId) {
        this.rating = rating;
        this.comment = comment;
        this.movieId = movieId;
        this.userId = userId;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public String getMovieId() {
        return movieId;
    }

    public void setMovieId(String movieId) {
        this.movieId = movieId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public Movie getMovie() {
        return new Movie(movieId);
    }

    public void setMovie(Movie movie) {
        this.movieId = movie.getId();
    }

    public User getUser() {
        return new User(userId);
    }

    public void setUser(User user) {
        this.userId = user.getId();
    }

    public String getId() {
        return id != null ? id.toString() : null;
    }
}
