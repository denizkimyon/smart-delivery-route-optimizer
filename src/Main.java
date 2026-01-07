import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) {
        List<Location> locations = loadLocations("locations.txt");
        List<Location> route = RouteOptimizer.optimize(locations);

        try (PrintWriter writer = new PrintWriter("route_report.csv")) {
            writer.println("From,To,Distance(km),Time(hours),FuelCost($)");

            double totalDistance = 0;
            double totalCost = 0;

            for (int i = 0; i < route.size() - 1; i++) {
                Location from = route.get(i);
                Location to = route.get(i + 1);

                double distance = from.distanceTo(to);
                double time = CostCalculator.travelTime(distance);
                double cost = CostCalculator.fuelCost(distance);

                totalDistance += distance;
                totalCost += cost;

                writer.printf("%s,%s,%.2f,%.2f,%.2f%n",
                        from.getName(), to.getName(),
                        distance, time, cost);
            }

            writer.printf("TOTAL,,%.2f,,%.2f%n", totalDistance, totalCost);
            System.out.println("Route optimization report generated.");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static List<Location> loadLocations(String fileName) {
        List<Location> locations = new ArrayList<>();

        try (InputStream is = Main.class
                .getClassLoader()
                .getResourceAsStream(fileName)) {

            Scanner sc = new Scanner(is);
            while (sc.hasNextLine()) {
                String[] parts = sc.nextLine().split(",");
                locations.add(new Location(
                        parts[0],
                        Double.parseDouble(parts[1]),
                        Double.parseDouble(parts[2])
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return locations;
    }
}
