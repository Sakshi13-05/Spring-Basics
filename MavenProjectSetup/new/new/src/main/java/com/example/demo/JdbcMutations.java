package com.example.demo;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class JdbcMutations {
    static long insertCourse(Connection conn, String title, int hours) throws SQLException {
        String sql = "INSERT INTO course (name,hours) VALUES (?,?)";

        try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, title);
            ps.setInt(2, hours);
            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    return keys.getLong(1);
                }
                throw new SQLException("Inserted but key not found");
            }
        }
    }

    public static void main(String[] args) {
        String URL = "jdbc:mysql://127.0.0.1:3306/sample";
        String DB = "root";
        String password = "Sak13@31";

        try (Connection conn = DriverManager.getConnection(URL, DB, password)) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the course name ");
            String title = sc.nextLine();
            System.out.println("Enter the hours");
            int hours = sc.nextInt();

            long id = insertCourse(conn, title, hours);
            System.out.println("ID is: " + id);

            sc.close();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
