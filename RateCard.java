import java.util.EnumMap;
import java.util.Map;

public class RateCard {
    private final Map<VehicleSize, Double> hourlyRates = new EnumMap<>(VehicleSize.class);
    private final Map<VehicleSize, Double> chargingFees = new EnumMap<>(VehicleSize.class);

    public RateCard() {
        // Default rates
        hourlyRates.put(VehicleSize.SMALL, 10.0);
        hourlyRates.put(VehicleSize.MEDIUM, 20.0);
        hourlyRates.put(VehicleSize.LARGE, 30.0);

        chargingFees.put(VehicleSize.SMALL, 5.0);
        chargingFees.put(VehicleSize.MEDIUM, 10.0);
        chargingFees.put(VehicleSize.LARGE, 15.0);
    }

    public double getHourlyRate(VehicleSize size) {
        return hourlyRates.getOrDefault(size, 0.0);
    }

    public double getChargingFee(VehicleSize size) {
        return chargingFees.getOrDefault(size, 0.0);
    }

    public void setHourlyRate(VehicleSize size, double rate) {
        hourlyRates.put(size, rate);
    }

    public void setChargingFee(VehicleSize size, double fee) {
        chargingFees.put(size, fee);
    }

    public double calculateAmount(ParkingSpot spot, long duration, boolean usedCharging) {
        double hourlyRate = getHourlyRate(spot.getSpotSize());
        double chargingFee = usedCharging ? getChargingFee(spot.getSpotSize()) : 0;
        return duration * hourlyRate + chargingFee;
    }
}