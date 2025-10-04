package com.academy.course.project.cinema.exception;

public class MovieRepositoryException extends Exception {
  public MovieRepositoryException(String message, Throwable cause) {
    super(message, cause);
  }

  public MovieRepositoryException(String message) {
        super(message);
    }
}
