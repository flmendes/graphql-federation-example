package com.example.review;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.List;

@ApplicationScoped
public class ReviewRepository implements PanacheRepository<Review> {

    public List<Review> findByMovieId(String movieId) {
        return find("movieId", movieId).list();
    }

    public List<Review> findByUserId(String userId) {
        return find("userId", userId).list();
    }
}