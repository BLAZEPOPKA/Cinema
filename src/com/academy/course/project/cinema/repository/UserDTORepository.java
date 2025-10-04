package com.academy.course.project.cinema.repository;

import com.academy.course.project.cinema.connection.AbstractConnection;
import com.academy.course.project.cinema.exception.ConnectionException;
import com.academy.course.project.cinema.exception.UserDTORepositoryException;
import com.academy.course.project.cinema.model.UserDTO;
import com.academy.course.project.cinema.model.UserRole;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDTORepository implements IUserDTORepository<UserDTO> {
    @Override
    public UserDTO searchForUserByLogin(String login) throws UserDTORepositoryException {
        String query = "SELECT * FROM Users WHERE login = ?";
        try (PreparedStatement stmt = AbstractConnection.get().prepareStatement(query)) {
            stmt.setString(1, login);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                int userId = rs.getInt("id");
                String userLogin = rs.getString("login");
                String userRoleString = rs.getString("userRole");
                UserRole userRole = UserRole.fromTitle(userRoleString);
                return new UserDTO(userId, userLogin, userRole);
            } else {
                return null;
            }
        } catch (ConnectionException e) {
            throw new UserDTORepositoryException("-- Ошибка подключения при чтении пользователя -- ", e);
        } catch (SQLException e) {
            throw new UserDTORepositoryException(" -- Ошибка при чтении пользователя -- ", e);
        }
    }

    @Override
    public boolean existsByLogin(String login) throws UserDTORepositoryException {
        String query = "SELECT COUNT(*) FROM Users WHERE login = ?";
        try (PreparedStatement stmt = AbstractConnection.get().prepareStatement(query)) {
            stmt.setString(1, login);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (ConnectionException e) {
            throw new UserDTORepositoryException(" -- Ошибка при проверке логина -- ", e);
        } catch (SQLException e) {
            throw new UserDTORepositoryException(" -- Ошибка при поиска логина -- ", e);
        }
        return false;
    }
}
