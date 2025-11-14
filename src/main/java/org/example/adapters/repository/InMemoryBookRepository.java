package org.example.adapters.repository;


import org.example.domain.model.Book;
import org.example.ports.repository.BookRepository;

import java.util.*;

public class InMemoryBookRepository implements BookRepository {
    private final Map<String, Book> store = new HashMap<>();
    public Optional<Book> findById(String id){ return Optional.ofNullable(store.get(id)); }
    public List<Book> findAll(){ return new ArrayList<>(store.values()); }
    public void save(Book book){ store.put(book.getId(), book); }
}
