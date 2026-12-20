package geometry;
/**
 * The type Velocity. represents the velocity of a ball.
 */
public class Velocity {
    //fields
    private double dx;
    private double dy;
    /**
     * constructs a velocity with a given dx and dy.
     *
     * @param dx the dx
     * @param dy the dy
     */
    public Velocity(double dx, double dy) {
        this.dx = dx;
        this.dy = dy;
    }
    /**
     * From angle and speed velocity.
     * Creates a new Velocity instance with the specified angle and speed.
     *
     * @param angle the angle  of the velocity in degrees/
     * @param speed the speed of the velocity
     * @return the velocity by dx dy.
     */
    public static Velocity fromAngleAndSpeed(double angle, double speed) {
        double dx, dy;
        double angleInRadians = Math.toRadians(angle);
        dy = -speed * Math.cos(angleInRadians);
        dx = speed * Math.sin(angleInRadians);
        return new Velocity(dx, dy);
    }
    // getters
    /**
     * Gets dx.
     *
     * @return the dx
     */
    public double getDx() {
        return this.dx;
    }
    /**
     * Gets dy.
     *
     * @return the dy
     */
    public double getDy() {
        return this.dy;
    }
    /**
     * Apply to point.Takes a point and add the dx to its x coordinate and the dy to its y coordinate.
     *
     * @param p the p: point to change.
     * @return the point: new point with the delta x and y changes.
     */
    public Point applyToPoint(Point p) {
        if (p == null) {
            return null;
        }
        return new Point(p.getX() + dx, p.getY() + dy);
    }
}