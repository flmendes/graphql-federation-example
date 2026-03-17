package com.example.user;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.util.List;

@ApplicationScoped
public class UserService {

    @Inject
    UserRepository userRepository;

    public List<User> findAll() {
        return userRepository.findAllUsers();
    }

    public User findById(String id) {
        return userRepository.findByUserId(id);
    }

    @Transactional
    public User create(String id, String username, String email) {
        return userRepository.createUser(id, username, email);
    }

    @Transactional
    public User update(String id, String username, String email) {
        User user = findById(id);
        if (user != null) {
            user.username = username;
            user.email = email;
            userRepository.persist(user);
        }
        return user;
    }

    @Transactional
    public boolean delete(String id) {
        User user = findById(id);
        if (user != null) {
            userRepository.delete(user);
            return true;
        }
        return false;
    }

    @Transactional
    public void initializeData() {
        if (userRepository.count() == 0) {
            create("1", "john_doe", "john@example.com");
            create("2", "jane_smith", "jane@example.com");
            create("3", "bob_johnson", "bob@example.com");
            create("4", "alice_williams", "alice@example.com");
            create("5", "charlie_brown", "charlie@example.com");
        }
    }
}