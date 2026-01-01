package com.quiz.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL = "jdbc:postgresql://localhost:5432/quizdb";
    private static final String USER = "postgres";        // your DB username
    private static final String PASSWORD = "SwatiGoni@2002"; // your DB password

    public static Connection getConnection() throws ClassNotFoundException, SQLException {
        Class.forName("org.postgresql.Driver");  // must be in classpath
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
