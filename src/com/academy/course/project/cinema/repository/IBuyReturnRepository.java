package com.academy.course.project.cinema.repository;


import com.academy.course.project.cinema.exception.BuyReturnRepositoryException;

public interface IBuyReturnRepository<T, R> {

    boolean buyTicket(T t, R r) throws BuyReturnRepositoryException;

    boolean returnTicket(T t, R r) throws BuyReturnRepositoryException;

}
