import java.util.*;

public class RouteOptimizer {

    public static List<Location> optimize(List<Location> locations) {
        List<Location> route = new ArrayList<>();
        Set<Location> unvisited = new HashSet<>(locations);

        Location current = locations.get(0); // Warehouse
        route.add(current);
        unvisited.remove(current);

        while (!unvisited.isEmpty()) {
            Location next = null;
            double bestScore = Double.MAX_VALUE;

            for (Location loc : unvisited) {
                double distance = current.distanceTo(loc);
                double cost = CostCalculator.fuelCost(distance);

                double score = distance + cost;
                if (score < bestScore) {
                    bestScore = score;
                    next = loc;
                }
            }

            route.add(next);
            unvisited.remove(next);
            current = next;
        }

        return route;
    }
}

