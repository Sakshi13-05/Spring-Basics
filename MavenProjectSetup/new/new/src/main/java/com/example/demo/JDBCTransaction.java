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
public class JDBCTransaction {
    static void enrollAterPayment(Connection conn, int courseID, int studentID) throws SQLException {
        String paymentStatus = "INSERT INTO payments (courseID,studentID,status) VALUES (?,?,?)";

        String enrollStatus = "INSERT INTO enrollments (paymentID, courseID,studentID) VALUES (?,?,?) ";

        try {
            conn.setAutoCommit(false);
            try (PreparedStatement payment_ps = conn.prepareStatement(paymentStatus, Statement.RETURN_GENERATED_KEYS);
                    PreparedStatement enroll_ps = conn.prepareStatement(enrollStatus)) {
                // operation1
                payment_ps.setInt(1, courseID);
                payment_ps.setInt(2, studentID);
                payment_ps.setString(3, "SUCCESS");

                payment_ps.executeUpdate();

                // Operation2
                int generatedPaymentID;

                try (ResultSet rs = payment_ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        generatedPaymentID = rs.getInt(1);
                    } else {
                        throw new SQLException("Creating payment failed, no ID obtained.");
                    }
                }
                enroll_ps.setInt(1, generatedPaymentID);
                enroll_ps.setInt(2, courseID);
                enroll_ps.setInt(3, studentID);

                enroll_ps.executeUpdate();

                conn.commit();
                System.out
                        .println(
                                "Transaction passed  :  paymentID " + generatedPaymentID + " and Enrollment committed");
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            conn.rollback();
        } finally {
            conn.setAutoCommit(true);
        }
    }

    public static void main(String[] args) {
        String URL = "jdbc:mysql://127.0.0.1:3306/sample";
        String DB = "root";
        String password = "Sak13@31";

        try (Connection conn = DriverManager.getConnection(URL, DB, password)) {
            Scanner sc = new Scanner(System.in);

            System.out.println("Enter course ID:-");
            int courseID = sc.nextInt();

            System.out.println("Enter student ID:-");
            int studentID = sc.nextInt();

            enrollAterPayment(conn, courseID, studentID);

            sc.close();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
