package src.main.java;

import java.util.Scanner;

public class Payment {

    public static String makePayment(double amount) {

        Scanner sc = new Scanner(System.in);

        System.out.println("\n------ PAYMENT SECTION ------");
        System.out.println("Total Amount: Rs. " + amount);

        System.out.println("\nSelect Payment Method:");
        System.out.println("1. Cash");
        System.out.println("2. UPI");
        System.out.println("3. Card");

        System.out.print("Enter your choice: ");

        int choice;

        try {
            choice = Integer.parseInt(sc.nextLine());

        } catch (NumberFormatException e) {
            System.out.println("Invalid Payment Choice!");
            return null;
        }

        String paymentMethod;

        switch (choice) {

            case 1:
                paymentMethod = "Cash";
                break;

            case 2:
                paymentMethod = "UPI";
                break;

            case 3:
                paymentMethod = "Card";
                break;

            default:
                System.out.println("Invalid Payment Choice!");
                return null;
        }

        System.out.println(paymentMethod + " Payment Selected.");
        System.out.println("Payment Successful!");
        System.out.println("Amount Paid: Rs. " + amount);

        return paymentMethod;
    }
}