package com.example.review;

import io.quarkus.runtime.StartupEvent;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;

@Singleton
public class DataInitializer {

    @Inject
    ReviewService reviewService;

    public void onStart(@Observes StartupEvent ev) {
        reviewService.initializeData();
    }
}