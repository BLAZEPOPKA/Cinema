package com.academy.course.project.cinema.service;

import com.academy.course.project.cinema.exception.RegistrationRepositoryException;
import com.academy.course.project.cinema.model.User;

import com.academy.course.project.cinema.model.UserDTO;
import com.academy.course.project.cinema.repository.IRegistrationRepository;

public class RegistrationService implements IRegistrationService<User> {

    IRegistrationRepository<User> cinemaRepository;
    IUserDTOService<UserDTO> userDTOService;

    public RegistrationService(IRegistrationRepository<User> cinemaRepository, IUserDTOService<UserDTO> userDTOService) {
        this.cinemaRepository = cinemaRepository;
        this.userDTOService = userDTOService;
    }

    @Override
    public boolean registration(User user) {
        if (userDTOService.existsByLogin(user.getLogin())) {
            return false;
        }
        try {
            return cinemaRepository.registration(user);
        } catch (RegistrationRepositoryException e) {
            return false;
        }
    }

    @Override
    public boolean loginToAccount(User user) {
        try {
            return cinemaRepository.loginToAccount(user);
        } catch (RegistrationRepositoryException e) {
            return false;
        }
    }
}
