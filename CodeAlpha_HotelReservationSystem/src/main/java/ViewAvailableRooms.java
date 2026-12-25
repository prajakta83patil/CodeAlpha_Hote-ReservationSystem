package src.main.java;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ViewAvailableRooms {

    public static void displayAvailableRooms() {

        String query = "SELECT * FROM rooms WHERE is_available = TRUE";

        Connection con = null;

        try {

            con = DBConnection.getConnection();

            if (con == null) {
                System.out.println("Database connection failed!");
                return;
            }

            Statement stmt = con.createStatement();

            ResultSet rs = stmt.executeQuery(query);

            System.out.println("\n------ AVAILABLE ROOMS ------");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("Room Number: "
                        + rs.getInt("room_number"));

                System.out.println("Room Type: "
                        + rs.getString("room_type"));

                System.out.println("Price: Rs. "
                        + rs.getDouble("price"));

                System.out.println("----------------------------");
            }

            if (!found) {
                System.out.println("No Available Rooms Found!");
            }

            rs.close();
            stmt.close();
            con.close();

        } catch (SQLException e) {

            System.out.println("Error Fetching Available Rooms!");
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        displayAvailableRooms();
    }
}