import controller.BookingController;
import controller.TrainController;
import controller.UserController;
import model.entity.Booking;
import model.entity.Train;
import model.entity.User;
import view.ConsoleView;
import view.IView;
import util.SystemConfig;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Main application class - entry point for the Railway Booking System.
 * Demonstrates MVC architecture with dependency injection.
 * 
 * Refactored Architecture:
 * - Model Layer:
 *   - model.entity: Pure data classes (User, Train, Ticket, Booking)
 *   - model.service: Business logic (BookingBuilder)
 * - Controller Layer: Request orchestration (UserController, TrainController, BookingController)
 * - View Layer: UI abstraction (IView, ConsoleView)
 * - Factory Layer: Object creation (TicketFactory, TrainPrototype)
 * - Util Layer: System utilities (SystemConfig)
 */
public class Main {
    private IView view;
    private UserController userController;
    private TrainController trainController;
    private BookingController bookingController;
    private SystemConfig config;

    public Main() {
        this.view = new ConsoleView();
        this.userController = new UserController(view);
        this.trainController = new TrainController(view);
        this.bookingController = new BookingController(view);
        this.config = SystemConfig.getInstance();
    }

    public void run() {
        ConsoleView consoleView = (ConsoleView) view;
        consoleView.displayWelcome();

        boolean running = true;
        while (running) {
            view.displayMainMenu();
            int choice = view.getIntInput("Enter your choice");

            switch (choice) {
                case 1:
                    handleUserRegistration();
                    break;
                case 2:
                    handleUserLogin();
                    break;
                case 3:
                    handleTrainSearch();
                    break;
                case 4:
                    handleBooking();
                    break;
                case 5:
                    handleViewBookings();
                    break;
                case 6:
                    handleCancelBooking();
                    break;
                case 7:
                    handleSystemConfiguration();
                    break;
                case 8:
                    running = false;
                    consoleView.displayGoodbye();
                    break;
                default:
                    view.displayError("Invalid choice. Please try again.");
            }
        }

        consoleView.close();
    }

    private void handleUserRegistration() {
        view.displayMessage("=== User Registration ===");
        String name = view.getInput("Enter your name");
        String email = view.getInput("Enter your email");
        String password = view.getInput("Enter password (min 6 characters)");
        String phone = view.getInput("Enter phone number");

        userController.registerUser(name, email, password, phone);
    }

    private void handleUserLogin() {
        view.displayMessage("=== User Login ===");
        String email = view.getInput("Enter your email");
        String password = view.getInput("Enter your password");

        userController.login(email, password);
    }

    private void handleTrainSearch() {
        view.displayMessage("=== Search Trains ===");
        
        List<Train> allTrains = trainController.getAllTrains();
        view.displayList("All Available Trains", allTrains);

        String searchMore = view.getInput("Would you like to search by route? (yes/no)");
        if (searchMore.equalsIgnoreCase("yes")) {
            String source = view.getInput("Enter source city");
            String destination = view.getInput("Enter destination city");
            
            LocalDate today = LocalDate.now();
            LocalDateTime searchDate = today.atStartOfDay();
            
            trainController.searchTrains(source, destination, searchDate);
        }
    }

    private void handleBooking() {
        if (!userController.isLoggedIn()) {
            view.displayError("Please login first to book tickets.");
            return;
        }

        view.displayMessage("=== Book Tickets ===");
        
        List<Train> trains = trainController.getAllTrains();
        view.displayList("Available Trains", trains);

        String trainNumber = view.getInput("Enter train number");
        Train selectedTrain = trainController.getTrainByNumber(trainNumber);

        if (selectedTrain == null) {
            return;
        }

        int numPassengers = view.getIntInput("Enter number of passengers");
        
        if (!trainController.checkAvailability(selectedTrain, numPassengers)) {
            return;
        }

        List<String> passengerNames = new ArrayList<>();
        for (int i = 0; i < numPassengers; i++) {
            String name = view.getInput("Enter passenger " + (i + 1) + " name");
            passengerNames.add(name);
        }

        view.displayMessage("Ticket Classes: AC, SLEEPER, GENERAL");
        String ticketClass = view.getInput("Enter ticket class");

        User currentUser = userController.getCurrentUser();
        String email = view.getInput("Enter contact email (default: " + currentUser.getEmail() + ")");
        if (email.trim().isEmpty()) {
            email = currentUser.getEmail();
        }

        String phone = view.getInput("Enter contact phone (default: " + currentUser.getPhone() + ")");
        if (phone.trim().isEmpty()) {
            phone = currentUser.getPhone();
        }

        bookingController.createBooking(
            currentUser, 
            selectedTrain, 
            passengerNames, 
            ticketClass, 
            email, 
            phone
        );
    }

    private void handleViewBookings() {
        if (!userController.isLoggedIn()) {
            view.displayError("Please login first to view bookings.");
            return;
        }

        User currentUser = userController.getCurrentUser();
        List<Booking> userBookings = bookingController.getUserBookings(currentUser.getUserId());
        
        view.displayList("Your Bookings", userBookings);
    }

    private void handleCancelBooking() {
        if (!userController.isLoggedIn()) {
            view.displayError("Please login first to cancel bookings.");
            return;
        }

        User currentUser = userController.getCurrentUser();
        List<Booking> userBookings = bookingController.getUserBookings(currentUser.getUserId());
        
        view.displayList("Your Bookings", userBookings);

        if (userBookings.isEmpty()) {
            return;
        }

        String bookingId = view.getInput("Enter booking ID to cancel");
        bookingController.cancelBooking(bookingId, currentUser.getUserId());
    }

    private void handleSystemConfiguration() {
        view.displayMessage("=== System Configuration (Singleton Pattern) ===");
        view.displayMessage("Current Configuration:");
        view.displayMessage("App Name: " + config.getConfigSetting("app.name"));
        view.displayMessage("Version: " + config.getConfigSetting("app.version"));
        view.displayMessage("Base Price per KM: $" + config.getBasePricePerKm());
        view.displayMessage("Max Bookings per User: " + config.getMaxBookingsPerUser());
        view.displayMessage("Maintenance Mode: " + config.isMaintenanceMode());
        view.displayMessage("\n" + config.toString());
    }

    public static void main(String[] args) {
        Main app = new Main();
        app.run();
    }
}
