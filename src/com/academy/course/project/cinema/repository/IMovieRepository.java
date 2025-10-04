package com.academy.course.project.cinema.repository;

import com.academy.course.project.cinema.exception.MovieRepositoryException;

import java.util.List;

public interface IMovieRepository<R> {

    List<R> readAllMovies() throws MovieRepositoryException;


}
