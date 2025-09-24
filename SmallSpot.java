
public class SmallSpot extends ParkingSpot {
    public SmallSpot(String spotId, boolean chargingFacility) {
        super(spotId, VehicleSize.SMALL, chargingFacility);
    }
    public VehicleSize getSpotSize() { return VehicleSize.SMALL; }
}