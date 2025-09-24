import java.util.Map;

public interface SpotFindingStrategy {
    ParkingSpot findSpot(Vehicle vehicle, Map<String, ParkingSpot> spots);
}