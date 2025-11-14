package org.example.service;



import org.example.domain.model.Book;
import org.example.domain.model.LoanTransaction;
import org.example.domain.model.User;
import org.example.ports.notification.NotificationSender;
import org.example.ports.repository.BookRepository;
import org.example.ports.repository.LoanRepository;
import org.example.ports.repository.UserRepository;

import java.time.LocalDate;
import java.util.List;

public class LoanService {
    private final BookRepository bookRepo;
    private final UserRepository userRepo;
    private final LoanRepository loanRepo;
    private final NotificationSender notifier;
    private final int loanDays = 14;

    public LoanService(BookRepository b, UserRepository u, LoanRepository l, NotificationSender n){
        this.bookRepo = b; this.userRepo = u; this.loanRepo = l; this.notifier = n;
    }

    public LoanTransaction borrowBook(String userId, String bookId){
        User user = userRepo.findById(userId).orElseThrow(() -> new IllegalArgumentException("User not found"));
        Book book = bookRepo.findById(bookId).orElseThrow(() -> new IllegalArgumentException("Book not found"));

        List<LoanTransaction> userLoans = loanRepo.findByUserId(userId);
        long active = userLoans.stream().filter(LoanTransaction::isOnLoan).count();
        if(active >= user.getMaxConcurrentLoans()) throw new IllegalStateException("Max loans exceeded");
        if(book.getAvailableCopies() <= 0) throw new IllegalStateException("No copies available");

        book.borrowOne();
        bookRepo.save(book);

        LoanTransaction loan = new LoanTransaction(userId, bookId, LocalDate.now(), LocalDate.now().plusDays(loanDays));
        loanRepo.save(loan);

        notifier.send(user.getEmail(), "Préstamo registrado", "Has tomado prestado: " + book.getTitle());
        return loan;
    }

    public void returnBook(String loanId) {
        LoanTransaction loan = loanRepo.findById(loanId)
                .orElseThrow(() -> new IllegalArgumentException("Loan not found"));

        if (!loan.isOnLoan()) {
            throw new IllegalStateException("Book already returned");
        }

        Book book = bookRepo.findById(loan.getBookId())
                .orElseThrow(() -> new IllegalArgumentException("Book not found"));

        loan.markReturned(LocalDate.now());
        loanRepo.save(loan);

        book.returnOne();
        bookRepo.save(book);

        User user = userRepo.findById(loan.getUserId())
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        notifier.send(user.getEmail(), "Devolución registrada", "Has devuelto: " + book.getTitle());
    }

}
