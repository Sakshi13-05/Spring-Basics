package com.example.demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class JDBCResults {
    record Courses(int courseID, String name, int hours) {
    };

    static void findAllCourses(Connection conn) {
        List<Courses> list = new ArrayList<>();

        String sql = "SELECT * FROM course";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    int id = rs.getInt("courseID");
                    String name = rs.getString("name");
                    int hours = rs.getInt("hours");

                    Courses c = new Courses(id, name, hours);
                    list.add(c);

                }
                System.out.println("List is->");
                System.out.println(list);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void main(String[] args) {
        String URL = "jdbc:mysql://127.0.0.1:3306/sample";
        String DB = "root";
        String password = "Sak13@31";

        try (Connection conn = DriverManager.getConnection(URL, DB, password)) {
            findAllCourses(conn);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
