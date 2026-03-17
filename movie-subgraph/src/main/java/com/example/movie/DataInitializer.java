package com.example.movie;

import io.quarkus.runtime.StartupEvent;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;

@Singleton
public class DataInitializer {

    @Inject
    MovieService movieService;

    public void onStart(@Observes StartupEvent ev) {
        movieService.initializeData();
    }
}