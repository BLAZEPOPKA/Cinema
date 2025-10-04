package com.academy.course.project.cinema.service;


public interface IRegistrationService<T> {

    boolean registration(T t);

    boolean loginToAccount(T t);
}
