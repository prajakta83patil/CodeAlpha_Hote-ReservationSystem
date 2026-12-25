package src.main.java;

import java.util.Scanner;

public class HotelReservationSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;

        do {

            System.out.println("\n==================================");
            System.out.println("     HOTEL RESERVATION SYSTEM");
            System.out.println("==================================");

            System.out.println("1. View All Rooms");
            System.out.println("2. View Available Rooms");
            System.out.println("3. Search Rooms");
            System.out.println("4. Book Room");
            System.out.println("5. View Booking Details");
            System.out.println("6. Cancel Booking");
            System.out.println("7. Exit");

            System.out.print("\nEnter Your Choice: ");

            String input = sc.nextLine();

            try {
                choice = Integer.parseInt(input);
            }
            catch (NumberFormatException e) {
                System.out.println("Invalid Input! Please Enter a Number.");
                choice = 0;
            }

            switch (choice) {

                case 1:
                    ViewRoomsTest.main(new String[]{});
                    break;

                case 2:
                    ViewAvailableRooms.displayAvailableRooms();
                    break;

                case 3:
                    SearchRooms.searchRoom();
                    break;

                case 4:
                    BookRoom.bookRoom();
                    break;

                case 5:
                    ViewBookingDetails.displayBookings();
                    break;

                case 6:
                    CancelBooking.cancelBooking();
                    break;

                case 7:
                    System.out.println("\nThank You for Using Hotel Reservation System!");
                    break;

                default:
                    System.out.println("Invalid Choice! Please Try Again.");

            }

        } while (choice != 7);

        sc.close();
    }
}