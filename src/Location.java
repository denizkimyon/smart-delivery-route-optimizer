public class Location {
    private String name;
    private double x;
    private double y;

    public Location(String name, double x, double y) {
        this.name = name;
        this.x = x;
        this.y = y;
    }

    public double distanceTo(Location other) {
        return Math.sqrt(
                Math.pow(x - other.x, 2) +
                        Math.pow(y - other.y, 2)
        );
    }

    public String getName() {
        return name;
    }
}

