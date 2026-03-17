package com.example.user;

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
public class UserResource {

    @Inject
    UserService userService;

    @Query("users")
    public List<User> getAllUsers() {
        return userService.findAll();
    }

    @Query("user")
    public User getUser(String id) {
        return userService.findById(id);
    }

}
