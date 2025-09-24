public class LargeSpot extends ParkingSpot {
    public LargeSpot(String spotId, boolean chargingFacility) {
        super(spotId, VehicleSize.LARGE, chargingFacility);
    }
    public VehicleSize getSpotSize() { return VehicleSize.LARGE; }
}