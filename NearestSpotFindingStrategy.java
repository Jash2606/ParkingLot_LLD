import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class NearestSpotFindingStrategy implements SpotFindingStrategy {
    public ParkingSpot findSpot(Vehicle vehicle, Map<String, ParkingSpot> spots) {
        // Prioritize charging if vehicle needs it
        List<ParkingSpot> candidates = new ArrayList<>();
        for (ParkingSpot spot : spots.values()) {
            if (spot.isAvailable() && spot.getSpotSize().ordinal() >= vehicle.getSizeRequired().ordinal()) {
                if (vehicle.needsCharging() && spot.hasCharging()) {
                    candidates.add(0, spot); // put charging spots at front
                } else {
                    candidates.add(spot);
                }
            }
        }
        return candidates.isEmpty() ? null : candidates.get(0);
    }
}