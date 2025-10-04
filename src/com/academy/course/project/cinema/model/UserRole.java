package com.academy.course.project.cinema.model;

public enum UserRole {
    USER("Пользователь"),
    MANAGER("Менеджер"),
    ADMIN("Администратор");

    private final String title;

    UserRole(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    @Override
    public String toString() {
        return "UserRole{" +
                "title='" + title + '\'' +
                '}';
    }

    public static UserRole fromTitle(String title) {
        for (UserRole role : values()) {
            if (role.getTitle().equals(title)) {
                return role;
            }
        }
        return null;
    }
}
