package com.academy.course.project.cinema.service;

import com.academy.course.project.cinema.exception.BuyReturnRepositoryException;
import com.academy.course.project.cinema.model.Ticket;
import com.academy.course.project.cinema.model.UserDTO;
import com.academy.course.project.cinema.repository.IBuyReturnRepository;


public class BuyReturnService implements IBuyReturnService<Ticket, UserDTO> {

    IBuyReturnRepository<Ticket, UserDTO> buyReturnRepository;

    public BuyReturnService(IBuyReturnRepository<Ticket, UserDTO> buyReturnRepository) {
        this.buyReturnRepository = buyReturnRepository;
    }

    @Override
    public boolean buyTicket(Ticket ticket, UserDTO userDTO) {
        try {
            return buyReturnRepository.buyTicket(ticket, userDTO);
        } catch (BuyReturnRepositoryException e) {
            return false;
        }
    }

    @Override
    public boolean returnTicket(Ticket ticket, UserDTO userDTO) {
        try {
            return buyReturnRepository.returnTicket(ticket, userDTO);
        } catch (BuyReturnRepositoryException e) {
            return false;
        }
    }
}
