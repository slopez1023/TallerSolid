package org.example.service;

import org.example.domain.model.Book;
import org.example.ports.repository.BookRepository;

import java.util.List;
import java.util.Optional;

public class BookService {

    private final BookRepository bookRepo;

    public BookService(BookRepository bookRepo) {
        this.bookRepo = bookRepo;
    }

    public void registerBook(Book book) {
        bookRepo.save(book);
    }

    public Optional<Book> findById(String id) {
        return bookRepo.findById(id);
    }

    public List<Book> getAll() {
        return bookRepo.findAll();
    }
}
