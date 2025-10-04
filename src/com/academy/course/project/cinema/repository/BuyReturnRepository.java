package com.academy.course.project.cinema.repository;

import com.academy.course.project.cinema.connection.AbstractConnection;
import com.academy.course.project.cinema.exception.BuyReturnRepositoryException;
import com.academy.course.project.cinema.exception.ConnectionException;
import com.academy.course.project.cinema.model.Ticket;
import com.academy.course.project.cinema.model.UserDTO;

import java.sql.PreparedStatement;
import java.sql.SQLException;


public class BuyReturnRepository implements IBuyReturnRepository<Ticket, UserDTO> {

    @Override
    public boolean buyTicket(Ticket ticket, UserDTO userDTO) throws BuyReturnRepositoryException {
        String query = "UPDATE Tickets SET userId = ?, isPurchased = ? WHERE id = ?";
        try (PreparedStatement stmt = AbstractConnection.get().prepareStatement(query)) {
            if (ticket.isPurchased()) {
                return false;
            } else {
                int userDTOId = userDTO.getId();
                ticket.setUserId(userDTOId);
                ticket.setPurchased(true);
                stmt.setInt(1, ticket.getUserId());
                stmt.setBoolean(2, ticket.isPurchased());
                stmt.setLong(3, ticket.getId());
                return stmt.executeUpdate() > 0;
            }
        } catch (ConnectionException e) {
            throw new BuyReturnRepositoryException("-- Ошибка подключения при чтении билетов для покупки -- ", e);
        } catch (SQLException e) {
            throw new BuyReturnRepositoryException(" -- Ошибка при чтении списка билетов для покупки -- ", e);
        }
    }

    @Override
    public boolean returnTicket(Ticket ticket, UserDTO userDTO) throws BuyReturnRepositoryException {
        String query = "UPDATE Tickets SET userId = ?, isPurchased = ? WHERE id = ?";
        try (PreparedStatement stmt = AbstractConnection.get().prepareStatement(query)) {
            if (!ticket.isPurchased()) {
                return false;
            } else {
                ticket.setUserId(0);
                ticket.setPurchased(false);
                stmt.setInt(1, ticket.getUserId());
                stmt.setBoolean(2, ticket.isPurchased());
                stmt.setLong(3, ticket.getId());
                return stmt.executeUpdate() > 0;
            }
        } catch (ConnectionException e) {
            throw new BuyReturnRepositoryException("-- Ошибка подключения при чтении билетов для возврата -- ", e);
        } catch (SQLException e) {
            throw new BuyReturnRepositoryException(" -- Ошибка при чтении списка билетов для возврата -- ", e);
        }
    }
}
