package com.academy.course.project.cinema.connection;

import com.academy.course.project.cinema.exception.ConnectionException;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public abstract class AbstractConnection {
    private static String url = "jdbc:mysql://127.127.126.25:3306/Cinema";
    private static String username = "root";
    private static String password = "";
    private static String driver = "com.mysql.cj.jdbc.Driver";
    private static Connection conn = null;


    public static Connection get() throws ConnectionException {
        try {
            Class.forName(driver);
            if (conn == null) {
                conn = DriverManager.getConnection(url, username, password);
            }
        } catch (SQLException | ClassNotFoundException e) {
            throw new ConnectionException("Ошибка подключения", e);
        }
        return conn;
    }

    private static void close() throws ConnectionException {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                throw new ConnectionException("Ошибка закрытия подключения", e);
            }
            conn = null;

        }
    }
}
