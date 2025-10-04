package com.academy.course.project.cinema.repository;

import com.academy.course.project.cinema.connection.AbstractConnection;
import com.academy.course.project.cinema.exception.ConnectionException;
import com.academy.course.project.cinema.exception.MovieRepositoryException;
import com.academy.course.project.cinema.model.Movie;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class MovieRepository implements IMovieRepository<Movie> {
    @Override
    public List<Movie> readAllMovies() throws MovieRepositoryException {
        List<Movie> movies = new ArrayList<>();
        String query = "SELECT id, name, date FROM Movies";
        try (PreparedStatement stmt = AbstractConnection.get().prepareStatement(query)) {
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String dateTimeString = rs.getString("date");
                LocalDateTime dateTime = getDateFromString(dateTimeString);
                Movie movie = new Movie(id, name, dateTime);
                movies.add(movie);
            }
        } catch (ConnectionException e) {
            throw new MovieRepositoryException(" -- Ошибка подключения при чтении всех фильмов -- ", e);
        } catch (SQLException e) {
            throw new MovieRepositoryException(" -- Ошибка при чтении списка фильмов -- ", e);
        }
        return movies;
    }

    private LocalDateTime getDateFromString(String dateTime) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy;HH::mm");
        return LocalDateTime.parse(dateTime, formatter);
    }

}
