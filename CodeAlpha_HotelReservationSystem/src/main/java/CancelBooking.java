package src.main.java;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class CancelBooking {

    public static void cancelBooking() {

        Scanner sc = new Scanner(System.in);

        System.out.println("\n------ CANCEL BOOKING ------");

        System.out.print("Enter Booking ID: ");

        int bookingId;
        
        try {
            bookingId = Integer.parseInt(sc.nextLine());
        
        } catch (NumberFormatException e) {
        
            System.out.println("Invalid Input! Please Enter Numbers Only.");
            return;
        }
        
        if (bookingId <= 0) {
        
            System.out.println("Booking ID must be greater than zero!");
            return;
        }

        Connection con = null;

        try {

            con = DBConnection.getConnection();

            if (con == null) {
                System.out.println("Database connection failed!");
                return;
            }

            con.setAutoCommit(false);

            // Check booking
            String query = "SELECT room_number, booking_status "
                    + "FROM bookings WHERE booking_id = ? FOR UPDATE";

            PreparedStatement pstmt = con.prepareStatement(query);

            pstmt.setInt(1, bookingId);

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {

                int roomNumber = rs.getInt("room_number");

                String status = rs.getString("booking_status");

                if (!status.equalsIgnoreCase("Confirmed")) {

                    con.rollback();

                    System.out.println("Booking is already cancelled!");

                    return;
                }

                // Update booking status
                String updateBooking = "UPDATE bookings "
                        + "SET booking_status = 'Cancelled' "
                        + "WHERE booking_id = ?";

                PreparedStatement bookingStmt =
                        con.prepareStatement(updateBooking);

                bookingStmt.setInt(1, bookingId);

                bookingStmt.executeUpdate();

                // Make room available
                String updateRoom = "UPDATE rooms "
                        + "SET is_available = TRUE "
                        + "WHERE room_number = ?";

                PreparedStatement roomStmt =
                        con.prepareStatement(updateRoom);

                roomStmt.setInt(1, roomNumber);

                roomStmt.executeUpdate();

                con.commit();

                System.out.println("\nBooking Cancelled Successfully!");
                System.out.println("Booking ID: " + bookingId);
                System.out.println("Room Number: " + roomNumber);
                System.out.println("Room is Available Again!");

            } else {

                con.rollback();

                System.out.println("Booking ID not found!");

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
        cancelBooking();
    }
}