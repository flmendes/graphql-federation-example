package com.example.movie;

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
public class MovieResource {

    @Inject
    MovieService movieService;

    @Query("movies")
    public List<Movie> getAllMovies() {
        return movieService.findAll();
    }

    @Query("movie")
    public Movie getMovie(String id) {
        return movieService.findById(id);
    }
}