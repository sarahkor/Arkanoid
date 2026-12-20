package geometry;
import java.util.Random;
/**
 * the type Point : represents a point in a 2-dimensional space.
 */
public class Point {
    //Fields
    /** The precision value used for comparing double values. */
    public static final double EPSILON = 0.00001;
    /** The x-coordinate of the point. */
    private double x;
    /** The y-coordinate of the point. */
    private double y;
    // constructor
    /**
     * Constructs a new point with the given coordinates.
     *
     * @param x The x-coordinate of the point.
     * @param y The y-coordinate of the point.
     */
    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }
    /**
     * Calculates the distance of this point to the other point.
     *
     * @param other The other point.
     * @return The distance between this point and the other point.
     */
    public double distance(Point other) {
        return Math.sqrt(((this.x - other.x) * (this.x - other.x)) + ((this.y - other.y) * (this.y - other.y)));
    }
    /**
     * Checks if two double values are approximately equal, within a small epsilon value.
     *
     * @param one The first double value.
     * @param two The second double value.
     * @return true if the two double values are approximately equal, false otherwise.
     */
    public static boolean equalsDoubles(double one, double two) {
        return Math.abs(one - two) < EPSILON;
    }
    /**
     * Checks if this point is equal to another point.
     *
     * @param other The other point.
     * @return true if this point is equal to the other point, false otherwise.
     */
    public boolean equals(Point other) {
        return equalsDoubles(this.getX(), other.getX()) && equalsDoubles(this.getY(), other.getY());
    }
    // Getters
    /**
     * Gets the x-coordinate of this point.
     *
     * @return The x-coordinate of this point.
     */
    public double getX() {
        return this.x;
    }
    /**
     * Gets the y-coordinate of this point.
     *
     * @return The y-coordinate of this point.
     */
    public double getY() {
        return this.y;
    }
    /**
     * Returns a string representation of the Point object.
     *
     * @return A string representation of the Point object in the format "Point(x,y)".
     */
    @Override
    public String toString() {
        return "Point(" + x + "," + y + ')';
    }
    /**
     * Generates a random Point within the specified bounds.
     *
     * @param xMin the minimum x-coordinate of the point
     * @param yMin the minimum y-coordinate of the point
     * @param xMax the maximum x-coordinate of the point
     * @param yMax the maximum y-coordinate of the point
     * @return a randomly generated Point with coordinates (x, y) where:
     *         xMin <= x <= xMax and yMin <= y <= yMax
     */
    public static Point randomPoint(double xMin, double yMin, double xMax, double yMax) {
        Random rand = new Random();
        double x = xMin + (xMax - xMin) * rand.nextDouble();
        double y = yMin + (yMax - yMin) * rand.nextDouble();
        return new Point(x, y);
    }
    /**
     * Calculates the difference in x-coordinates between this point and another point.
     *
     * @param p2 The other point.
     * @return The difference in x-coordinates.
     */
    public double deltaX(Point p2) {
        return this.getX() - p2.getX();
    }
    /**
     * Calculates the difference in y-coordinates between this point and another point.
     *
     * @param p2 The other point.
     * @return The difference in y-coordinates.
     */
    public double deltaY(Point p2) {
        return this.getY() - p2.getY();
    }
}