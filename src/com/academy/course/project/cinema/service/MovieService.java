package com.academy.course.project.cinema.service;

import com.academy.course.project.cinema.exception.MovieRepositoryException;
import com.academy.course.project.cinema.model.Movie;
import com.academy.course.project.cinema.repository.IMovieRepository;

import java.util.List;

public class MovieService implements IMovieService<Movie> {

    IMovieRepository<Movie> movieRepository;

    public MovieService(IMovieRepository<Movie> movieRepository) {
        this.movieRepository = movieRepository;
    }

    @Override
    public List<Movie> readAllMoviesEndTickets() {
        try {
            return movieRepository.readAllMovies();
        } catch (MovieRepositoryException e) {
            return null;
        }
    }
}
