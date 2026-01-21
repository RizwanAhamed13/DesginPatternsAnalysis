package model.entity;

/**
 * Abstract base entity for all ticket types.
 * Part of Model.Entity layer - defines ticket data structure.
 * Demonstrates Open/Closed Principle (OCP).
 */
public abstract class Ticket {
    protected String ticketId;
    protected String trainNumber;
    protected String passengerName;
    protected String seatNumber;
    protected double basePrice;

    public Ticket(String ticketId, String trainNumber, String passengerName, String seatNumber, double basePrice) {
        this.ticketId = ticketId;
        this.trainNumber = trainNumber;
        this.passengerName = passengerName;
        this.seatNumber = seatNumber;
        this.basePrice = basePrice;
    }

    public abstract double calculatePrice();
    public abstract String getTicketType();

    // Getters
    public String getTicketId() {
        return ticketId;
    }

    public String getTrainNumber() {
        return trainNumber;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public double getBasePrice() {
        return basePrice;
    }

    @Override
    public String toString() {
        return "Ticket{" +
                "ticketId='" + ticketId + '\'' +
                ", type='" + getTicketType() + '\'' +
                ", trainNumber='" + trainNumber + '\'' +
                ", passengerName='" + passengerName + '\'' +
                ", seatNumber='" + seatNumber + '\'' +
                ", price=" + calculatePrice() +
                '}';
    }
}
