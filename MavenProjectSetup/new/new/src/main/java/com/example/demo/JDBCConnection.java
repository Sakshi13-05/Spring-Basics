package com.example.demo;

import java.util.*;

import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Connection;

import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class JDBCConnection {
    static void getCourseIDByTitle(Connection conn, String name) {
        String sql = "SELECT courseID from course where name=?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    System.out.println(rs.getLong("courseID"));
                }
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void main(String[] args) {
        String DB_URL = "jdbc:mysql://127.0.0.1:3306/sample";
        String DB_Username = "root";
        String DB_Password = "Sak13@31";

        try (Connection conn = DriverManager.getConnection(DB_URL, DB_Username, DB_Password)) {
            Scanner sc = new Scanner(System.in);
            System.out.println("enter the course title");
            String title = sc.nextLine();

            getCourseIDByTitle(conn, title);

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
