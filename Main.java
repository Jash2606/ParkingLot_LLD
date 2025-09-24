// Main.java
public class Main {

    public static void main(String[] args) throws InterruptedException {
        // 1. Initialize the Parking Lot
        RateCard rateCard = new RateCard();
        SpotFindingStrategy spotFindingStrategy = new NearestSpotFindingStrategy();
        ParkingLot parkingLot = new ParkingLot(spotFindingStrategy, rateCard);

        // 2. Add Parking Spots
        parkingLot.addSpot(new SmallSpot("S01", true)); // Small spot with charging
        parkingLot.addSpot(new MediumSpot("M01", false)); // Medium spot without charging
        parkingLot.addSpot(new LargeSpot("L01", true)); // Large spot with charging

        // 3. Add Gates
        EntryGate entryGate = new EntryGate();
        ExitGate exitGate = new ExitGate();
        parkingLot.addEntryGate(entryGate);
        parkingLot.addExitGate(exitGate);

        // 4. Simulate Vehicle Entry
        System.out.println("--- Vehicle Entry Simulation ---");
        Vehicle car = new Vehicle("CAR-123", VehicleSize.MEDIUM, false);
        Ticket ticket = parkingLot.assignSpot(car, entryGate);

        if (ticket != null) {
            System.out.println("Vehicle " + car.getVehicleNo() + " assigned to spot " + ticket.getSpotId());
            System.out.println("Ticket ID: " + ticket.getTicketId());
            System.out.println("Entry Time: " + ticket.getEntryTime());
        } else {
            System.out.println("Sorry, no spot available for vehicle " + car.getVehicleNo());
            return;
        }

        // 5. Simulate Parking Duration (wait for 2 seconds for demonstration)
        System.out.println("\nVehicle is parked...");
        Thread.sleep(2000); // Represents the vehicle being parked for a duration

        // 6. Simulate Vehicle Exit
        System.out.println("\n--- Vehicle Exit Simulation ---");
        Bill bill = parkingLot.releaseSpot(ticket, exitGate);

        if (bill != null) {
            System.out.println("Vehicle " + car.getVehicleNo() + " is exiting.");
            System.out.println("Bill generated:");
            System.out.println(bill.generateBillSummary());
            System.out.println("Bill object created successfully.");
        } else {
            System.out.println("Could not process the exit for ticket " + ticket.getTicketId());
        }
    }
}