package com.academy.course.project.cinema.model;

import java.time.LocalDateTime;
import java.util.List;

public class Movie {

    private int id;
    private String name;
    private LocalDateTime dateTime;
    private List<Ticket> listOfTickets;


    public Movie(int id, String name, LocalDateTime dateTime) {
        this.id = id;
        this.name = name;
        this.dateTime = dateTime;
    }

    public Movie(int id) {
        this.id = id;
    }

    public Movie(int id, String name, LocalDateTime dateTime, List<Ticket> listOfTickets) {
        this.id = id;
        this.name = name;
        this.dateTime = dateTime;
        this.listOfTickets = listOfTickets;
    }

    public Movie(String name, LocalDateTime dateTime, List<Ticket> listOfTickets) {
        this.name = name;
        this.dateTime = dateTime;
        this.listOfTickets = listOfTickets;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }

    public List<Ticket> getListOfTickets() {
        return listOfTickets;
    }

    public void setListOfTickets(List<Ticket> listOfTickets) {
        this.listOfTickets = listOfTickets;
    }

    @Override
    public String toString() {
        return String.format("Фильм [ID: %d | Название: '%s' | Дата и время: %s]", id, name, dateTime);
    }
}
