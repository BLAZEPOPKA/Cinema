package com.academy.course.project.cinema.service;


import java.util.List;

public interface ITicketService<T, R> {

    List<T> readTicketsForMovies(R r);

    List<T> readUserTickets(R r);

    T readTicketById(R r);
}
