package com.example.user;

import io.quarkus.runtime.StartupEvent;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;

@Singleton
public class DataInitializer {

    @Inject
    UserService userService;

    public void onStart(@Observes StartupEvent ev) {
        userService.initializeData();
    }
}