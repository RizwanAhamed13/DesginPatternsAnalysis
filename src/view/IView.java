package view;

/**
 * Interface for view implementations.
 * Demonstrates Interface Segregation Principle (ISP) and Dependency Inversion Principle (DIP).
 * Allows easy switching between different view implementations (Console, GUI, Web).
 */
public interface IView {
    /**
     * Display the main menu to the user.
     */
    void displayMainMenu();

    /**
     * Display a message to the user.
     */
    void displayMessage(String message);

    /**
     * Display an error message.
     */
    void displayError(String errorMessage);

    /**
     * Display a success message.
     */
    void displaySuccess(String successMessage);

    /**
     * Get text input from the user.
     */
    String getInput(String prompt);

    /**
     * Get integer input from the user.
     */
    int getIntInput(String prompt);

    /**
     * Get double input from the user.
     */
    double getDoubleInput(String prompt);

    /**
     * Display booking confirmation details.
     */
    void displayBookingDetails(Object booking);

    /**
     * Display list of items (trains, bookings, etc.).
     */
    void displayList(String title, java.util.List<?> items);

    /**
     * Clear the screen/console.
     */
    void clearScreen();
}
