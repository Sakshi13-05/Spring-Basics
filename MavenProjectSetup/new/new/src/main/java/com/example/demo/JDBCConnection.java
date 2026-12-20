package com.example.demo;

import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Connection;

import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class JDBCConnection {
    public static void main(String[] args) {
        String DB_URL = "jdbc:mysql://127.0.0.1:3306/failsafe_db";
        String DB_Username = "root";
        String DB_Password = "Sak13@31";

        try (Connection conn = DriverManager.getConnection(DB_URL, DB_Username, DB_Password)) {
            System.out.println("Connected :" + !conn.isClosed());
            System.out.println("Database :" + conn.getMetaData().getDatabaseProductName());
            System.out.println("Driver :" + conn.getMetaData().getDriverName());
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
