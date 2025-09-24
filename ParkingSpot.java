public class ParkingSpot {
    private String spotId;
    private boolean isAvailable = true;
    private boolean chargingFacility;
    private Vehicle vehicle;
    private final VehicleSize spotSize; // Spot size is now a property

    public ParkingSpot(String spotId, VehicleSize spotSize, boolean chargingFacility) {
        this.spotId = spotId;
        this.spotSize = spotSize;
        this.chargingFacility = chargingFacility;
    }

    public boolean isAvailable() { return isAvailable; }
    public boolean hasCharging() { return chargingFacility; }
    public VehicleSize getSpotSize() { return spotSize; }
    public String getSpotId() { return spotId; }
    public Vehicle getVehicle() { return vehicle; }


    public void assignVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
        this.isAvailable = false;
    }

    public void removeVehicle() {
        this.vehicle = null;
        this.isAvailable = true;
    }

    public int getFloor() {
        // First digit of spotId represents floor
        return Integer.parseInt(String.valueOf(spotId.charAt(0)));
    }
}