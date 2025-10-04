package com.academy.course.project.cinema.service;


public interface IUserDTOService<T> {

    T searchForUserByLogin(String login);

    boolean existsByLogin(String Login);
}
