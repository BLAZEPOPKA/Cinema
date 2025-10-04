package com.academy.course.project.cinema.exception;

public class UserDTORepositoryException extends Exception {
    public UserDTORepositoryException(String message, Throwable cause) {
        super(message, cause);
    }

    public UserDTORepositoryException(String message) {
        super(message);
    }
}
