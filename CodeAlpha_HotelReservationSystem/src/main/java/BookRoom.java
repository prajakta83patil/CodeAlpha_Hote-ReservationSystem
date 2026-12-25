package src.main.java;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class BookRoom {

    public static void bookRoom() {

        Scanner sc = new Scanner(System.in);

        System.out.println("\n------ ROOM BOOKING ------");

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine().trim();
        
        if (name.isEmpty()) {
            System.out.println("Customer Name cannot be empty!");
            return;
        }
        
        System.out.print("Enter Phone Number: ");
        String phone = sc.nextLine().trim();
        
        if (!phone.matches("[0-9]{10}")) {
            System.out.println("Please Enter Valid 10 Digit Phone Number!");
            return;
        }
        
        int roomNumber;
        int days;
        
        try {
            System.out.print("Enter Room Number: ");
            roomNumber = Integer.parseInt(sc.nextLine());
        
            System.out.print("Enter Number of Days: ");
            days = Integer.parseInt(sc.nextLine());
        
        } catch (NumberFormatException e) {
            System.out.println("Invalid Input! Please Enter Numbers Only.");
            return;
        }
        
        if (days <= 0) {
            System.out.println("Number of Days Must Be Greater Than Zero!");
            return;
        }

       

        Connection con = null;

        try {

            con = DBConnection.getConnection();

            if (con == null) {
                System.out.println("Database connection failed!");
                return;
            }

            // Start transaction
            con.setAutoCommit(false);

            // Check room availability
            String roomQuery = "SELECT * FROM rooms " + "WHERE room_number = ? AND is_available = TRUE FOR UPDATE";

            PreparedStatement roomStmt = con.prepareStatement(roomQuery);

            roomStmt.setInt(1, roomNumber);

            ResultSet rs = roomStmt.executeQuery();

            if (rs.next()) {

                double price = rs.getDouble("price");

                double totalAmount = price * days;

                // Payment Process
                String paymentMethod = Payment.makePayment(totalAmount);

                if (paymentMethod == null) {
                    con.rollback();
                    System.out.println("Payment Failed! Booking Cancelled.");
                    return;
                }

                // Insert customer
                String customerQuery = "INSERT INTO customers " + "(customer_name, phone_number) VALUES (?, ?)";

                PreparedStatement customerStmt = con.prepareStatement(
                        customerQuery,
                        PreparedStatement.RETURN_GENERATED_KEYS
                );

                customerStmt.setString(1, name);
                customerStmt.setString(2, phone);

                customerStmt.executeUpdate();

                ResultSet generatedKeys = customerStmt.getGeneratedKeys();

                int customerId = 0;

                if (generatedKeys.next()) {
                    customerId = generatedKeys.getInt(1);
                } else {
                    throw new SQLException("Customer ID not generated!");
                }

                // Insert booking
                String bookingQuery = "INSERT INTO bookings " + "(customer_id, room_number, number_of_days, " + "total_amount, booking_status, payment_method) " + "VALUES (?, ?, ?, ?, ?, ?)";

                PreparedStatement bookingStmt = con.prepareStatement(bookingQuery);

                bookingStmt.setInt(1, customerId);
                bookingStmt.setInt(2, roomNumber);
                bookingStmt.setInt(3, days);
                bookingStmt.setDouble(4, totalAmount);
                bookingStmt.setString(5, "Confirmed");
                bookingStmt.setString(6, paymentMethod);

                bookingStmt.executeUpdate();

                // Update room availability
                String updateQuery = "UPDATE rooms " + "SET is_available = FALSE WHERE room_number = ?";

                PreparedStatement updateStmt = con.prepareStatement(updateQuery);

                updateStmt.setInt(1, roomNumber);

                updateStmt.executeUpdate();

                // Save all changes
                con.commit();

                System.out.println("\n------ BOOKING CONFIRMED ------");
                System.out.println("Customer ID: " + customerId);
                System.out.println("Customer Name: " + name);
                System.out.println("Room Number: " + roomNumber);
                System.out.println("Number of Days: " + days);
                System.out.println("Total Amount: Rs. " + totalAmount);
                System.out.println("Payment Method: "+ paymentMethod);
                System.out.println("Booking Saved Successfully!");
                System.out.println("Room Availability Updated!");
                System.out.println("Transaction Committed Successfully!");

            } else {

                con.rollback();

                System.out.println("Room is not available or does not exist!");

            }

        } catch (SQLException e) {

            try {
                if (con != null) {
                    con.rollback();
                    System.out.println("Transaction Rolled Back!");
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }

            e.printStackTrace();

        } finally {

            try {
                if (con != null) {
                    con.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        bookRoom();
    }
}