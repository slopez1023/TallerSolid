package org.example.service;

import org.example.domain.model.User;
import org.example.ports.repository.UserRepository;

import java.util.Optional;

public class UserService {

    private final UserRepository userRepo;

    public UserService(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    public void registerUser(User user) {
        userRepo.save(user);
    }

    public Optional<User> findById(String id) {
        return userRepo.findById(id);
    }
}
