package com.academy.course.project.cinema.repository;

import com.academy.course.project.cinema.exception.RegistrationRepositoryException;

public interface IRegistrationRepository<T> {

    boolean registration (T t) throws RegistrationRepositoryException;

    boolean loginToAccount(T t) throws RegistrationRepositoryException;


}
