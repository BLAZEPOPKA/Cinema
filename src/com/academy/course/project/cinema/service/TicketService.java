package com.academy.course.project.cinema.service;

import com.academy.course.project.cinema.exception.TicketRepositoryException;
import com.academy.course.project.cinema.model.Ticket;
import com.academy.course.project.cinema.repository.ITicketRepository;

import java.util.List;

public class TicketService implements ITicketService<Ticket, Long> {

    ITicketRepository<Ticket, Long> ticketRepository;

    public TicketService(ITicketRepository<Ticket, Long> ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    @Override
    public List<Ticket> readTicketsForMovies(Long id) {
        try {
            return ticketRepository.readTicketsForMovies(id);
        } catch (TicketRepositoryException e) {
            return null;
        }
    }

    @Override
    public List<Ticket> readUserTickets(Long id) {
        try {
            return ticketRepository.readUserTickets(id);
        } catch (TicketRepositoryException e) {
            return null;
        }
    }

    @Override
    public Ticket readTicketById(Long id) {
        try {
            return ticketRepository.readTicketById(id);
        } catch (TicketRepositoryException e) {
            return null;
        }
    }
}
