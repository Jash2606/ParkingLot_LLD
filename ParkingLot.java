import java.util.*;

public class ParkingLot {
    private Map<String, ParkingSpot> spots = new HashMap<>();
    private List<EntryGate> entryGates = new ArrayList<>();
    private List<ExitGate> exitGates = new ArrayList<>();
    private final SpotFindingStrategy spotFindingStrategy;
    private final RateCard rateCard;

    public ParkingLot(SpotFindingStrategy spotFindingStrategy, RateCard rateCard) {
        this.spotFindingStrategy = spotFindingStrategy;
        this.rateCard = rateCard;
    }

    public void addSpot(ParkingSpot spot) {
        spots.put(spot.getSpotId(), spot);
    }

    public void addEntryGate(EntryGate gate) {
        entryGates.add(gate);
    }

    public void addExitGate(ExitGate gate) {
        exitGates.add(gate);
    }

    public Ticket assignSpot(Vehicle vehicle, EntryGate gate) {
        ParkingSpot spot = spotFindingStrategy.findSpot(vehicle, spots);
        if (spot != null) {
            return gate.generateTicket(vehicle, spot);
        }
        return null;
    }

    public Bill releaseSpot(Ticket ticket, ExitGate gate) {
        ParkingSpot spot = spots.get(ticket.getSpotId());
        if (spot != null) {
            // Pass the rateCard to the gate to generate the bill
            return gate.generateBill(ticket, spot, this.rateCard);
        }
        return null;
    }
    
    // Getter for the rate card if you want to update prices from the main application
    public RateCard getRateCard() {
        return rateCard;
    }
}