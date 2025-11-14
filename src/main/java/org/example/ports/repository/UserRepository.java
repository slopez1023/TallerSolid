package org.example.ports.repository;

import org.example.domain.model.User;
import java.util.Optional;

public interface UserRepository {
    Optional<User> findById(String id);
    void save(User user);
}
