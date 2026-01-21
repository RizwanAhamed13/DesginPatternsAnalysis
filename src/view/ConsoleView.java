package view;

import java.util.List;
import java.util.Scanner;

/**
 * Console-based implementation of IView interface.
 * Completely separated from business logic, demonstrates MVC pattern.
 */
public class ConsoleView implements IView {
    private Scanner scanner;

    public ConsoleView() {
        this.scanner = new Scanner(System.in);
    }

    @Override
    public void displayMainMenu() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("   RAILWAY BOOKING SYSTEM - Main Menu");
        System.out.println("=".repeat(50));
        System.out.println("1. Register New User");
        System.out.println("2. Login");
        System.out.println("3. Search Trains");
        System.out.println("4. Book Ticket");
        System.out.println("5. View My Bookings");
        System.out.println("6. Cancel Booking");
        System.out.println("7. System Configuration");
        System.out.println("8. Exit");
        System.out.println("=".repeat(50));
    }

    @Override
    public void displayMessage(String message) {
        System.out.println("\n[INFO] " + message);
    }

    @Override
    public void displayError(String errorMessage) {
        System.out.println("\n[ERROR] " + errorMessage);
    }

    @Override
    public void displaySuccess(String successMessage) {
        System.out.println("\n[SUCCESS] " + successMessage);
    }

    @Override
    public String getInput(String prompt) {
        System.out.print(prompt + ": ");
        return scanner.nextLine().trim();
    }

    @Override
    public int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt + ": ");
                int value = Integer.parseInt(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                displayError("Invalid number. Please try again.");
            }
        }
    }

    @Override
    public double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt + ": ");
                double value = Double.parseDouble(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                displayError("Invalid number. Please try again.");
            }
        }
    }

    @Override
    public void displayBookingDetails(Object booking) {
        System.out.println("\n" + "-".repeat(50));
        System.out.println("   BOOKING CONFIRMATION");
        System.out.println("-".repeat(50));
        System.out.println(booking.toString());
        System.out.println("-".repeat(50));
    }

    @Override
    public void displayList(String title, List<?> items) {
        System.out.println("\n" + "-".repeat(50));
        System.out.println("   " + title);
        System.out.println("-".repeat(50));
        
        if (items == null || items.isEmpty()) {
            System.out.println("No items to display.");
        } else {
            for (int i = 0; i < items.size(); i++) {
                System.out.println((i + 1) + ". " + items.get(i));
            }
        }
        System.out.println("-".repeat(50));
    }

    @Override
    public void clearScreen() {
        // Simple console clear (works on most terminals)
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    public void displayWelcome() {
        clearScreen();
        System.out.println("\n" + "=".repeat(50));
        System.out.println("  WELCOME TO RAILWAY BOOKING SYSTEM");
        System.out.println("  Demonstrating MVC + SOLID + Design Patterns");
        System.out.println("=".repeat(50));
    }

    public void displayGoodbye() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("  Thank you for using Railway Booking System!");
        System.out.println("=".repeat(50));
    }

    public void close() {
        if (scanner != null) {
            scanner.close();
        }
    }
}
