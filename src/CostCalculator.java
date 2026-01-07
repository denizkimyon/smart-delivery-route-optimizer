public class CostCalculator {

    private static final double FUEL_COST_PER_KM = 0.8;
    private static final double SPEED_KMH = 50;

    public static double fuelCost(double distance) {
        return distance * FUEL_COST_PER_KM;
    }

    public static double travelTime(double distance) {
        return distance / SPEED_KMH;
    }
}

