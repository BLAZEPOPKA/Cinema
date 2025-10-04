package com.academy.course.project.cinema.model;

public class Ticket {
    private int id;
    private int userId;
    private int movieId;
    private int seatNumber;
    private double prise;
    private boolean isPurchased;

    public Ticket(int id, int userId, int movieId, int seatNumber, double prise, boolean isPurchased) {
        this.id = id;
        this.userId = userId;
        this.movieId = movieId;
        this.seatNumber = seatNumber;
        this.prise = prise;
        this.isPurchased = isPurchased;


    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(int seatNumber) {
        this.seatNumber = seatNumber;
    }

    public int getMovieId() {
        return movieId;
    }

    public void setMovieId(int movieId) {
        this.movieId = movieId;
    }

    public double getPrise() {
        return prise;
    }

    public void setPrise(double prise) {
        this.prise = prise;
    }

    public boolean isPurchased() {
        return isPurchased;
    }

    public void setPurchased(boolean purchased) {
        isPurchased = purchased;
    }

    @Override
    public String toString() {
        return String.format("Билет [ID: %d | Пользователь ID: %d | Фильм ID: %d | Место: %d | Цена: %.2f | Куплен: %b]",
                id, userId, movieId, seatNumber, prise, isPurchased);
    }
}
