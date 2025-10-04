package com.academy.course.project.cinema.exception;

public class BuyReturnRepositoryException extends RuntimeException {
    public BuyReturnRepositoryException(String message, Throwable cause) {
        super(message, cause);
    }

    public BuyReturnRepositoryException(String message) {
        super(message);
    }
}
