package com.academy.course.project.cinema.model;

public class UserDTO {

    private int id;
    private String login;
    private UserRole userRole;

    public UserDTO(int id, String login, UserRole userRole) {
        this.id = id;
        this.login = login;
        this.userRole = userRole;
    }

    public UserDTO(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public UserRole getUserRole() {
        return userRole;
    }

    public void setUserRole(UserRole userRole) {
        this.userRole = userRole;
    }

    @Override
    public String toString() {
        return String.format("Пользователь [ID: %d | Логин: '%s' | Роль: %s]", id, login, userRole);
    }
}
