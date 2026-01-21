package model.entity;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Booking entity - pure data class.
 * Part of Model.Entity layer - represents booking data.
 * Created using Builder Pattern (see BookingBuilder in model.service package).
 */
public class Booking {
    private String bookingId;
    private String userId;
    private Train train;
    private List<Ticket> tickets;
    private LocalDateTime bookingTime;
    private String paymentStatus;
    private double totalAmount;
    private String contactEmail;
    private String contactPhone;

    public Booking(String bookingId, String userId, Train train, List<Ticket> tickets,
                   LocalDateTime bookingTime, String paymentStatus, double totalAmount,
                   String contactEmail, String contactPhone) {
        this.bookingId = bookingId;
        this.userId = userId;
        this.train = train;
        this.tickets = tickets;
        this.bookingTime = bookingTime;
        this.paymentStatus = paymentStatus;
        this.totalAmount = totalAmount;
        this.contactEmail = contactEmail;
        this.contactPhone = contactPhone;
    }

    // Getters
    public String getBookingId() {
        return bookingId;
    }

    public String getUserId() {
        return userId;
    }

    public Train getTrain() {
        return train;
    }

    public List<Ticket> getTickets() {
        return tickets;
    }

    public LocalDateTime getBookingTime() {
        return bookingTime;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getContactPhone() {
        return contactPhone;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    @Override
    public String toString() {
        return "Booking{" +
                "bookingId='" + bookingId + '\'' +
                ", userId='" + userId + '\'' +
                ", train=" + train.getTrainNumber() +
                ", tickets=" + tickets.size() +
                ", bookingTime=" + bookingTime +
                ", paymentStatus='" + paymentStatus + '\'' +
                ", totalAmount=" + totalAmount +
                '}';
    }
}
