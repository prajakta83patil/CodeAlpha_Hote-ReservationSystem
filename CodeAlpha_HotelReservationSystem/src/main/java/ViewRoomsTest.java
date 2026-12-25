package src.main.java;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ViewRoomsTest {

    public static void main(String[] args) {

        Connection con = null;

        try {

            con = DBConnection.getConnection();

            if (con == null) {
                System.out.println("Database connection failed!");
                return;
            }

            String query = "SELECT * FROM rooms";

            Statement stmt = con.createStatement();

            ResultSet rs = stmt.executeQuery(query);

            System.out.println("\n------ HOTEL ROOMS ------");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("Room Number: "
                        + rs.getInt("room_number"));

                System.out.println("Room Type: "
                        + rs.getString("room_type"));

                System.out.println("Price: Rs. "
                        + rs.getDouble("price"));

                System.out.println("Available: "
                        + rs.getBoolean("is_available"));

                System.out.println("----------------------");
            }

            if (!found) {
                System.out.println("No rooms found!");
            }

            rs.close();
            stmt.close();
            con.close();

        } catch (SQLException e) {

            System.out.println("Error Fetching Room Details!");
            e.printStackTrace();
        }
    }
}