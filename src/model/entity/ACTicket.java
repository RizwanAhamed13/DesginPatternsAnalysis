package model.entity;

/**
 * AC (Air Conditioned) Ticket entity.
 * Part of Model.Entity layer - concrete ticket type.
 * Demonstrates Liskov Substitution Principle (LSP).
 */
public class ACTicket extends Ticket {
    private static final double AC_MULTIPLIER = 2.5;

    public ACTicket(String ticketId, String trainNumber, String passengerName, String seatNumber, double basePrice) {
        super(ticketId, trainNumber, passengerName, seatNumber, basePrice);
    }

    @Override
    public double calculatePrice() {
        return basePrice * AC_MULTIPLIER;
    }

    @Override
    public String getTicketType() {
        return "AC";
    }
}
