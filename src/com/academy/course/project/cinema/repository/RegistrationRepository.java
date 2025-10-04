package com.academy.course.project.cinema.repository;

import com.academy.course.project.cinema.connection.AbstractConnection;
import com.academy.course.project.cinema.exception.RegistrationRepositoryException;
import com.academy.course.project.cinema.exception.ConnectionException;
import com.academy.course.project.cinema.model.User;
import com.academy.course.project.cinema.model.UserRole;


import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class RegistrationRepository implements IRegistrationRepository<User> {

    @Override
    public boolean registration(User user) throws RegistrationRepositoryException {
        String query = "INSERT INTO Users (login, password, userRole) VALUES (?, ?, ?)";
        try (PreparedStatement stmt = AbstractConnection.get().prepareStatement(query)) {
            stmt.setString(1, user.getLogin());
            stmt.setString(2, user.getPassword());
            stmt.setString(3, UserRole.USER.getTitle());
            return stmt.executeUpdate() > 0;
        } catch (ConnectionException e) {
            throw new RegistrationRepositoryException(" -- Ошибка регистрации пользователя -- ", e);
        } catch (SQLException e) {
            throw new RegistrationRepositoryException(" -- Ошибка при добавлении пользователя -- ", e);
        }
    }

    @Override
    public boolean loginToAccount(User user) throws RegistrationRepositoryException {
        String query = "SELECT * FROM Users WHERE login = ? AND password = ?";
        try (PreparedStatement stmt = AbstractConnection.get().prepareStatement(query)) {
            stmt.setString(1, user.getLogin());
            stmt.setString(2, user.getPassword());
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {

                return true;
            }

        } catch (ConnectionException e) {
            throw new RegistrationRepositoryException(" -- Ошибка входа пользователя -- ", e);
        } catch (SQLException e) {
            throw new RegistrationRepositoryException(" -- Пользователя с таким логином не существует -- ", e);
        }
        return false;
    }
}




