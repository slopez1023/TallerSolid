package org.example.domain.exceptions;

public class MaxLoansExceededException extends RuntimeException {
    public MaxLoansExceededException(String message) {
        super(message);
    }
}
