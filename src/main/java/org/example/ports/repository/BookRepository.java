package org.example.ports.repository;
import org.example.domain.model.Book;
import java.util.Optional;
import java.util.List;

public interface BookRepository {
    Optional<Book> findById(String id);
    List<Book> findAll();
    void save(Book book);
}
