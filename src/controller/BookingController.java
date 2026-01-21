package controller;

import model.entity.*;
import model.service.BookingBuilder;
import factory.TicketFactory;
import factory.TrainPrototype;
import util.SystemConfig;
import view.IView;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Booking Controller - handles all booking-related operations.
 * Part of Controller layer - orchestrates business logic.
 * Demonstrates Single Responsibility Principle (SRP).
 */
public class BookingController {
    private IView view;
    private Map<String, Booking> bookings;
    private TrainPrototype trainPrototype;
    private SystemConfig config;

    public BookingController(IView view) {
        this.view = view;
        this.bookings = new HashMap<>();
        this.trainPrototype = new TrainPrototype();
        this.config = SystemConfig.getInstance();
    }

    public Booking createBooking(User user, Train train, List<String> passengerNames, 
                                 String ticketClass, String contactEmail, String contactPhone) {
        
        if (config.isMaintenanceMode()) {
            view.displayError("System is currently under maintenance. Please try again later.");
            return null;
        }

        if (passengerNames == null || passengerNames.isEmpty()) {
            view.displayError("At least one passenger name is required.");
            return null;
        }

        if (!train.bookSeats(passengerNames.size())) {
            view.displayError("Not enough seats available on this train.");
            return null;
        }

        try {
            String bookingId = "BKG-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();

            List<Ticket> tickets = new ArrayList<>();
            double basePrice = config.calculateDistancePrice(500);

            for (int i = 0; i < passengerNames.size(); i++) {
                String ticketId = "TKT-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
                String seatNumber = generateSeatNumber(ticketClass, i + 1);
                
                Ticket ticket = TicketFactory.createTicket(
                    ticketClass,
                    ticketId,
                    train.getTrainNumber(),
                    passengerNames.get(i),
                    seatNumber,
                    basePrice
                );
                tickets.add(ticket);
            }

            Booking booking = new BookingBuilder(bookingId, user.getUserId())
                    .train(train)
                    .tickets(tickets)
                    .contactEmail(contactEmail)
                    .contactPhone(contactPhone)
                    .paymentStatus("CONFIRMED")
                    .build();

            bookings.put(bookingId, booking);

            view.displaySuccess("Booking created successfully! Booking ID: " + bookingId);
            view.displayBookingDetails(booking);

            return booking;
        } catch (Exception e) {
            train.releaseSeats(passengerNames.size());
            view.displayError("Failed to create booking: " + e.getMessage());
            return null;
        }
    }

    public boolean cancelBooking(String bookingId, String userId) {
        Booking booking = bookings.get(bookingId);
        
        if (booking == null) {
            view.displayError("Booking not found: " + bookingId);
            return false;
        }

        if (!booking.getUserId().equals(userId)) {
            view.displayError("You are not authorized to cancel this booking.");
            return false;
        }

        booking.getTrain().releaseSeats(booking.getTickets().size());
        booking.setPaymentStatus("CANCELLED");
        
        view.displaySuccess("Booking " + bookingId + " has been cancelled successfully.");
        return true;
    }

    public List<Booking> getUserBookings(String userId) {
        List<Booking> userBookings = new ArrayList<>();
        for (Booking booking : bookings.values()) {
            if (booking.getUserId().equals(userId)) {
                userBookings.add(booking);
            }
        }
        return userBookings;
    }

    public Booking getBooking(String bookingId) {
        return bookings.get(bookingId);
    }

    private String generateSeatNumber(String ticketClass, int seatIndex) {
        String prefix;
        switch (ticketClass.toUpperCase()) {
            case "AC":
                prefix = "A";
                break;
            case "SLEEPER":
                prefix = "S";
                break;
            case "GENERAL":
                prefix = "G";
                break;
            default:
                prefix = "X";
        }
        return prefix + String.format("%03d", seatIndex);
    }

    public TrainPrototype getTrainPrototype() {
        return trainPrototype;
    }
}
