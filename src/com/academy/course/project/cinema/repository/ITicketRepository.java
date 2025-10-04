package com.academy.course.project.cinema.repository;

import com.academy.course.project.cinema.exception.TicketRepositoryException;


import java.util.List;

public interface ITicketRepository<T, R> {

    List<T> readTicketsForMovies(R r) throws TicketRepositoryException;

    List<T> readUserTickets(R r) throws TicketRepositoryException;

    T readTicketById(R r) throws TicketRepositoryException;

}
