import java.time.LocalDateTime;
import java.util.UUID;

class ExitGate extends Gate {
    public Bill generateBill(Ticket ticket, ParkingSpot spot, RateCard rateCard) {
        long duration = java.time.Duration.between(ticket.getEntryTime(), LocalDateTime.now()).toHours();
        boolean usedCharging = spot.hasCharging() && spot.getVehicle() != null && spot.getVehicle().needsCharging();

        // Use the RateCard to calculate the amount
        double amount = rateCard.calculateAmount(spot, duration, usedCharging);

        spot.removeVehicle();
        return new Bill(UUID.randomUUID().toString(), ticket.getTicketId(), duration, amount, usedCharging);
    }
}