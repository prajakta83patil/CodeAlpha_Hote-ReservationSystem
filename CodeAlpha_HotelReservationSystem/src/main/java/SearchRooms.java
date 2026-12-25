package src.main.java;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class SearchRooms {

    public static void searchRoom() {

        Scanner sc = new Scanner(System.in);

        System.out.println("\nEnter Room Type (Standard / Deluxe / Suite):");
        String type = sc.nextLine().trim();
        
        if (type.isEmpty()) {
            System.out.println("Room Type cannot be empty!");
            return;
        }
        
        if (!type.equalsIgnoreCase("Standard")
                && !type.equalsIgnoreCase("Deluxe")
                && !type.equalsIgnoreCase("Suite")) {
        
            System.out.println("Invalid Room Type! Please Enter Standard, Deluxe or Suite.");
            return;
        }

        String query = "SELECT * FROM rooms WHERE room_type = ? AND is_available = TRUE";

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement pstmt = con.prepareStatement(query);

            pstmt.setString(1, type);

            ResultSet rs = pstmt.executeQuery();

            boolean found = false;

            System.out.println("\n------ SEARCH RESULTS ------");

            while (rs.next()) {

                found = true;

                System.out.println("Room Number: " + rs.getInt("room_number"));
                System.out.println("Room Type: " + rs.getString("room_type"));
                System.out.println("Price: Rs. " + rs.getDouble("price"));
                System.out.println("----------------------------");
            }

            if (!found) {
                System.out.println("No available rooms found!");
            }

            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        searchRoom();
    }
}