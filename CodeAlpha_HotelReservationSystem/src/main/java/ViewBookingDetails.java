package src.main.java;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ViewBookingDetails {

    public static void displayBookings() {

        String query = "SELECT b.booking_id, c.customer_name, "
                + "c.phone_number, r.room_number, r.room_type, "
                + "b.number_of_days, b.total_amount, "
                + "b.booking_status, b.payment_method, b.booking_date "
                + "FROM bookings b "
                + "JOIN customers c ON b.customer_id = c.customer_id "
                + "JOIN rooms r ON b.room_number = r.room_number "
                + "ORDER BY b.booking_id";

        try {

            Connection con = DBConnection.getConnection();

            if (con == null) {
                System.out.println("Database connection failed!");
                return;
            }
            
            PreparedStatement pstmt = con.prepareStatement(query);

            ResultSet rs = pstmt.executeQuery();

            System.out.println("\n========== HOTEL BOOKING DETAILS ==========");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("\nBooking ID: "
                        + rs.getInt("booking_id"));

                System.out.println("Customer Name: "
                        + rs.getString("customer_name"));

                System.out.println("Phone Number: "
                        + rs.getString("phone_number"));

                System.out.println("Room Number: "
                        + rs.getInt("room_number"));

                System.out.println("Room Type: " + rs.getString("room_type"));

                System.out.println("Number of Days: " + rs.getInt("number_of_days"));

                System.out.println("Total Amount: Rs. " + rs.getDouble("total_amount"));

                System.out.println("Booking Status: " + rs.getString("booking_status"));
                System.out.println("Payment Method: " + rs.getString("payment_method"));

                System.out.println("Booking Date: " + rs.getTimestamp("booking_date"));

                System.out.println("----------------------------------------");
            }

            if (!found) {
                System.out.println("No bookings found!");
            }

            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        displayBookings();
    }
}