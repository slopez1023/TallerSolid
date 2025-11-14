package org.example;

import org.example.adapters.notification.ConsoleNotificationSender;
import org.example.adapters.repository.InMemoryBookRepository;
import org.example.adapters.repository.InMemoryLoanRepository;
import org.example.adapters.repository.InMemoryUserRepository;
import org.example.domain.model.Book;
import org.example.domain.model.User;
import org.example.service.BookService;
import org.example.service.LoanService;
import org.example.service.UserService;

public class Main {
    public static void main(String[] args) {

        // -----------------------------
        // Inicialización de repositorios
        // -----------------------------
        InMemoryBookRepository bookRepo = new InMemoryBookRepository();
        InMemoryUserRepository userRepo = new InMemoryUserRepository();
        InMemoryLoanRepository loanRepo = new InMemoryLoanRepository();

        // Notificador por consola
        ConsoleNotificationSender notifier = new ConsoleNotificationSender();

        // -----------------------------
        // Inicialización de servicios
        // -----------------------------
        BookService bookService = new BookService(bookRepo);
        UserService userService = new UserService(userRepo);
        LoanService loanService = new LoanService(bookRepo, userRepo, loanRepo, notifier);

        // -----------------------------
        // Registrar datos iniciales (seed)
        // -----------------------------
        Book book1 = new Book("b1", "El Quijote", "Miguel de Cervantes", "ISBN-001", 3);
        Book book2 = new Book("b2", "Cien años de soledad", "Gabriel García Márquez", "ISBN-002", 2);

        bookService.registerBook(book1);
        bookService.registerBook(book2);

        User user1 = new User("u1", "Santiago", "santiago@example.com", 3);
        userService.registerUser(user1);

        System.out.println("📚 Libros y usuarios registrados correctamente.\n");

        // -----------------------------
        // Realizar préstamo
        // -----------------------------
        System.out.println("🔹 Realizando un préstamo...");
        var loan = loanService.borrowBook("u1", "b1");
        System.out.println("   ✔ Préstamo realizado. Loan ID = " + loan.getId() + "\n");

        // -----------------------------
        // Realizar devolución
        // -----------------------------
        System.out.println("🔹 Realizando devolución...");
        loanService.returnBook(loan.getId());
        System.out.println("   ✔ Devolución realizada correctamente.\n");

        // -----------------------------
        // Mostrar libros disponibles
        // -----------------------------
        System.out.println("📘 Estado final de los libros:");
        bookService.getAll().forEach(b -> {
            System.out.println(" - " + b.getTitle() +
                    " | Copias disponibles: " + b.getAvailableCopies());
        });

        System.out.println("\n🏁 Ejecución completa.");
    }
}
