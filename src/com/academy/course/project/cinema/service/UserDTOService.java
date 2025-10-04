package com.academy.course.project.cinema.service;

import com.academy.course.project.cinema.exception.UserDTORepositoryException;
import com.academy.course.project.cinema.model.UserDTO;
import com.academy.course.project.cinema.repository.IUserDTORepository;

public class UserDTOService implements IUserDTOService<UserDTO> {
    IUserDTORepository<UserDTO> userDTORepository;

    public UserDTOService(IUserDTORepository<UserDTO> userDTORepository) {
        this.userDTORepository = userDTORepository;
    }

    @Override
    public UserDTO searchForUserByLogin(String login) {
        try {
            return userDTORepository.searchForUserByLogin(login);
        } catch (UserDTORepositoryException e) {
            return null;
        }
    }

    @Override
    public boolean existsByLogin(String login) {
        try {
            return userDTORepository.existsByLogin(login);
        } catch (UserDTORepositoryException e) {
            return false;
        }
    }
}
