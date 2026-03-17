package com.example.user;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.List;

@ApplicationScoped
public class UserRepository implements PanacheRepository<User> {

    public User findByUserId(String userId) {
        return find("id", userId).firstResult();
    }

    public List<User> findAllUsers() {
        return listAll();
    }

    public User createUser(String userId, String username, String email) {
        User user = new User(userId, username, email);
        persist(user);
        return user;
    }
}