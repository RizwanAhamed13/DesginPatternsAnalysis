package model.service;

import model.entity.Booking;
import model.entity.Train;
import model.entity.Ticket;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Builder service for constructing Booking entities.
 * Part of Model.Service layer - contains object construction logic.
 * Demonstrates Builder Pattern.
 */
public class BookingBuilder {
    private String bookingId;
    private String userId;
    private Train train;
    private List<Ticket> tickets;
    private LocalDateTime bookingTime;
    private String paymentStatus;
    private double totalAmount;
    private String contactEmail;
    private String contactPhone;

    public BookingBuilder(String bookingId, String userId) {
        this.bookingId = bookingId;
        this.userId = userId;
        this.bookingTime = LocalDateTime.now();
        this.paymentStatus = "PENDING";
    }

    public BookingBuilder train(Train train) {
        this.train = train;
        return this;
    }

    public BookingBuilder tickets(List<Ticket> tickets) {
        this.tickets = tickets;
        return this;
    }

    public BookingBuilder paymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
        return this;
    }

    public BookingBuilder totalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
        return this;
    }

    public BookingBuilder contactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
        return this;
    }

    public BookingBuilder contactPhone(String contactPhone) {
        this.contactPhone = contactPhone;
        return this;
    }

    public Booking build() {
        // Validation
        if (train == null) {
            throw new IllegalStateException("Train must be specified");
        }
        if (tickets == null || tickets.isEmpty()) {
            throw new IllegalStateException("At least one ticket must be specified");
        }
        
        // Calculate total if not set
        if (totalAmount == 0) {
            totalAmount = tickets.stream()
                    .mapToDouble(Ticket::calculatePrice)
                    .sum();
        }

        return new Booking(bookingId, userId, train, tickets, bookingTime, 
                          paymentStatus, totalAmount, contactEmail, contactPhone);
    }
}
