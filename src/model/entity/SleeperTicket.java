package model.entity;

/**
 * Sleeper Ticket entity.
 * Part of Model.Entity layer - concrete ticket type.
 * Demonstrates Liskov Substitution Principle (LSP).
 */
public class SleeperTicket extends Ticket {
    private static final double SLEEPER_MULTIPLIER = 1.5;

    public SleeperTicket(String ticketId, String trainNumber, String passengerName, String seatNumber, double basePrice) {
        super(ticketId, trainNumber, passengerName, seatNumber, basePrice);
    }

    @Override
    public double calculatePrice() {
        return basePrice * SLEEPER_MULTIPLIER;
    }

    @Override
    public String getTicketType() {
        return "SLEEPER";
    }
}
