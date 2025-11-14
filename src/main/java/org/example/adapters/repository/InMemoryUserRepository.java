package org.example.adapters.repository;

import org.example.domain.model.User;
import org.example.ports.repository.UserRepository;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class InMemoryUserRepository implements UserRepository {

    private final Map<String, User> store = new HashMap<>();

    @Override
    public Optional<User> findById(String id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public void save(User user) {
        store.put(user.getId(), user);
    }
}
