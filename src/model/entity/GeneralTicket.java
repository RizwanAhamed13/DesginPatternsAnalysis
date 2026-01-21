package model.entity;

/**
 * General (Economy) Ticket entity.
 * Part of Model.Entity layer - concrete ticket type.
 * Demonstrates Liskov Substitution Principle (LSP).
 */
public class GeneralTicket extends Ticket {
    private static final double GENERAL_MULTIPLIER = 1.0;

    public GeneralTicket(String ticketId, String trainNumber, String passengerName, String seatNumber, double basePrice) {
        super(ticketId, trainNumber, passengerName, seatNumber, basePrice);
    }

    @Override
    public double calculatePrice() {
        return basePrice * GENERAL_MULTIPLIER;
    }

    @Override
    public String getTicketType() {
        return "GENERAL";
    }
}
