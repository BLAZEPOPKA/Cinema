package com.academy.course.project.cinema.repository;

import com.academy.course.project.cinema.exception.UserDTORepositoryException;

public interface IUserDTORepository<T> {

    T searchForUserByLogin(String login) throws UserDTORepositoryException;

    boolean existsByLogin(String login) throws UserDTORepositoryException;

}
