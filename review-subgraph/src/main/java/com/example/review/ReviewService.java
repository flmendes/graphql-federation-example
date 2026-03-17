package com.example.review;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.util.List;

@ApplicationScoped
public class ReviewService {

    @Inject
    ReviewRepository reviewRepository;

    public List<Review> findAll() {
        return reviewRepository.listAll();
    }

    public Review findById(Long id) {
        return reviewRepository.findById(id);
    }

    public List<Review> findByMovieId(String movieId) {
        return reviewRepository.findByMovieId(movieId);
    }

    public List<Review> findByUserId(String userId) {
        return reviewRepository.findByUserId(userId);
    }

    @Transactional
    public Review create(int rating, String comment, String movieId, String userId) {
        Review review = new Review(rating, comment, movieId, userId);
        reviewRepository.persist(review);
        return review;
    }

    @Transactional
    public Review update(Long id, int rating, String comment, String movieId, String userId) {
        Review review = findById(id);
        if (review != null) {
            review.rating = rating;
            review.comment = comment;
            review.movieId = movieId;
            review.userId = userId;
            reviewRepository.persist(review);
        }
        return review;
    }

    @Transactional
    public boolean delete(Long id) {
        return reviewRepository.deleteById(id);
    }

    @Transactional
    public void initializeData() {
        if (reviewRepository.count() == 0) {
            create(5, "A masterpiece of cinema", "1", "1");
            create(5, "One of the greatest films ever made", "2", "2");
            create(5, "Best superhero movie ever", "3", "3");
            create(4, "Brilliant and unconventional storytelling", "4", "1");
            create(5, "Mind-bending and visually stunning", "5", "4");
            create(4, "Raw and thought-provoking", "6", "2");
            create(5, "Revolutionary sci-fi", "7", "5");
            create(4, "Great performances all around", "1", "3");
        }
    }
}