package com.example.review;

import io.smallrye.graphql.api.federation.Resolver;
import io.smallrye.graphql.api.federation.link.Import;
import io.smallrye.graphql.api.federation.link.Link;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.graphql.GraphQLApi;
import org.eclipse.microprofile.graphql.Query;

import java.util.List;

import static io.smallrye.graphql.api.federation.link.Link.FEDERATION_SPEC_LATEST_URL;

@GraphQLApi
@ApplicationScoped
@Link(url = FEDERATION_SPEC_LATEST_URL, _import = {
        @Import(name = "@key"),
        @Import(name = "@external"),
        @Import(name = "@extends"),
        @Import(name = "@provides"),
        @Import(name = "@requires")
})
public class ReviewResource {

    @Inject
    ReviewService reviewService;

    @Query("reviews")
    public List<Review> getAllReviews() {
        return reviewService.findAll();
    }

    @Query("review")
    public Review getReview(String id) {
        return reviewService.findById(Long.parseLong(id));
    }

    @Resolver
    public Movie resolveMovie(String id) {
        Movie movie = new Movie(id);
        movie.setReviews(reviewService.findByMovieId(id));
        return movie;
    }

    @Resolver
    public User resolveUser(String id) {
        User user = new User(id);
        user.setReviews(reviewService.findByUserId(id));
        return user;
    }
}
