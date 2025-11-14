package org.example.domain.model;

import java.time.LocalDate;
import java.util.UUID;

public class LoanTransaction {
    public enum Status { ON_LOAN, RETURNED }

    private final String id;
    private final String userId;
    private final String bookId;
    private final LocalDate loanDate;
    private final LocalDate dueDate;
    private LocalDate returnedDate;
    private Status status;

    public LoanTransaction(String userId, String bookId, LocalDate loanDate, LocalDate dueDate) {
        this.id = UUID.randomUUID().toString();
        this.userId = userId; this.bookId = bookId; this.loanDate = loanDate; this.dueDate = dueDate;
        this.status = Status.ON_LOAN;
    }

    public String getId(){ return id; }
    public String getUserId(){ return userId; }
    public String getBookId(){ return bookId; }
    public boolean isOnLoan(){ return this.status == Status.ON_LOAN; }
    public void markReturned(LocalDate returnedDate){
        this.returnedDate = returnedDate;
        this.status = Status.RETURNED;
    }
}
