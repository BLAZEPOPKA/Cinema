package com.academy.course.project.cinema.repository;

import com.academy.course.project.cinema.connection.AbstractConnection;
import com.academy.course.project.cinema.exception.ConnectionException;
import com.academy.course.project.cinema.exception.TicketRepositoryException;
import com.academy.course.project.cinema.model.Ticket;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TicketRepository implements ITicketRepository<Ticket, Long> {
    @Override
    public List<Ticket> readTicketsForMovies(Long id) throws TicketRepositoryException {
        List<Ticket> tickets = new ArrayList<>();
        String query = "SELECT id, userId, movieId, seatNumber, prise, isPurchased  FROM Tickets WHERE movieId = ?";
        try (PreparedStatement stmt = AbstractConnection.get().prepareStatement(query)) {
            stmt.setLong(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                while (rs.next()) {
                    int ticketId = rs.getInt("id");
                    int userId = rs.getInt("userId");
                    int movieId = rs.getInt("movieId");
                    int seatNumber = rs.getInt("seatNumber");
                    double prise = rs.getDouble("prise");
                    boolean isPurchased = rs.getBoolean("isPurchased");
                    Ticket ticket = new Ticket(ticketId, userId, movieId, seatNumber, prise, isPurchased);
                    tickets.add(ticket);
                }
                return tickets;
            }
        } catch (ConnectionException e) {
            throw new TicketRepositoryException("-- Ошибка подключения при чтении билетов для фильма -- ", e);
        } catch (SQLException e) {
            throw new TicketRepositoryException(" -- Ошибка при чтении списка билетов для фильма -- ", e);
        }
        return null;
    }

    @Override
    public List<Ticket> readUserTickets(Long id) throws TicketRepositoryException {
        List<Ticket> tickets = new ArrayList<>();
        String query = "SELECT id, userId, movieId, seatNumber, prise, isPurchased  FROM Tickets WHERE userId = ?";
        try (PreparedStatement stmt = AbstractConnection.get().prepareStatement(query)) {
            stmt.setLong(1, id);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                int ticketId = rs.getInt("id");
                int userId = rs.getInt("userId");
                int movieId = rs.getInt("movieId");
                int seatNumber = rs.getInt("seatNumber");
                double prise = rs.getDouble("prise");
                boolean isPurchased = rs.getBoolean("isPurchased");
                Ticket ticket = new Ticket(ticketId, userId, movieId, seatNumber, prise, isPurchased);
                tickets.add(ticket);
            }
        } catch (ConnectionException e) {
            throw new TicketRepositoryException("-- Ошибка подключения при чтении билетов для пользователя -- ", e);
        } catch (SQLException e) {
            throw new TicketRepositoryException(" -- Ошибка при чтении списка билетов для пользователя -- ", e);
        }
        return tickets;
    }

    @Override
    public Ticket readTicketById(Long id) throws TicketRepositoryException {
        String query = "SELECT id, userId, movieId, seatNumber, prise, isPurchased  FROM Tickets WHERE id = ?";
        try (PreparedStatement stmt = AbstractConnection.get().prepareStatement(query)) {
            stmt.setLong(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                int ticketId = rs.getInt("id");
                int userId = rs.getInt("userId");
                int movieId = rs.getInt("movieId");
                int seatNumber = rs.getInt("seatNumber");
                double prise = rs.getDouble("prise");
                boolean isPurchased = rs.getBoolean("isPurchased");
                return new Ticket(ticketId, userId, movieId, seatNumber, prise, isPurchased);
            }
        } catch (ConnectionException e) {
            throw new TicketRepositoryException("-- Ошибка подключения при чтении билета -- ", e);
        } catch (SQLException e) {
            throw new TicketRepositoryException(" -- Ошибка при чтении билета -- ", e);
        }
        return null;
    }

}



