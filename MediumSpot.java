public class MediumSpot extends ParkingSpot {
    public MediumSpot(String spotId, boolean chargingFacility) {
        super(spotId, VehicleSize.MEDIUM, chargingFacility);
    }
    public VehicleSize getSpotSize() { return VehicleSize.MEDIUM; }
}