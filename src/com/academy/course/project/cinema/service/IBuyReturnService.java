package com.academy.course.project.cinema.service;


public interface IBuyReturnService<T, R> {

    boolean buyTicket(T t, R r);

    boolean returnTicket(T t, R r);
}
