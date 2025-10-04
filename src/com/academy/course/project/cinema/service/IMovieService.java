package com.academy.course.project.cinema.service;


import java.util.List;

public interface IMovieService<R> {

    List<R> readAllMoviesEndTickets();

}
