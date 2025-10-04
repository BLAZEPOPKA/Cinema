package com.academy.course.project.cinema.exception;

public class RegistrationRepositoryException extends Exception {
    public RegistrationRepositoryException(String message) {
        super(message);
    }

    public RegistrationRepositoryException(String message, Throwable cause) {
    super(message, cause);
  }
}
