package geometry;
/**
 * the type Line func : represents a linear function of a line.
 */
public class LineFunc {
    /**
     * The constant EPSILON.
     */
    public static final int VERTICAL_LINES_SLOPE = (-1);
    // Fields
    private final double slope;
    private final Point p1;
    private final Point p2;
    private final double constant;
    /**
     * Constructs a new LinearFunction object with the given two points.
     *
     * @param p1 the p1: point on the line.
     * @param p2 the p2: point on the line.
     */
    public LineFunc(Point p1, Point p2) {
        this.p1 = p1;
        this.p2 = p2;
        this.slope = findSlope(p1, p2);
        this.constant = findConstant(p1);
    }
    /**
     * Constructs a new LinearFunction object of the given line.
     *
     * @param line the line that we create the function for.
     */
    public LineFunc(Line line) {
        this(line.start(), line.end());
    }
    /**
     * Gets point one.
     *
     * @return the point one
     */
    public Point getP1() {
        return this.p1;
    }
    /**
     * Gets point two.
     *
     * @return the point two
     */
    public Point getP2() {
        return this.p2;
    }
    /**
     * Finds the slope of two given points.
     *
     * @param p1 the p1:the first point that defines the linear function.
     * @param p2 the p2 the second point that defines the linear function.
     * @return the incline.
     */
    public double findSlope(Point p1, Point p2) {
        double deltaX = p1.deltaX(p2);
        if (deltaX == 0) {
            throw new IllegalArgumentException("Cannot calculate slope, deltaX is zero.");
        }
        return p1.deltaY(p2) / deltaX;
    }
    /**
     * Find constant double.Calculates the constant of the linear function
     * with the given point.
     *
     * @param p1 the p 1
     * @return the double
     */
    public double findConstant(Point p1) {
        return p1.getY() - (this.slope * p1.getX());
    }
    /**
     * Gets slope.
     *
     * @return the slope of the line.
     */
    public double getSlope() {
        return this.slope;
    }
    /**
     * Gets const.
     *
     * @return the const
     */
    public double getConst() {
        return this.constant;
    }
    /**
     * String linear function string.
     *
     * @return the string
     */
    public String stringLinearFunc() {
        return "Y = " + slope + "X + " + constant;
    }
    /**
     * Calculates the intersection point of this linear function with another linear function.
     *
     * @param otherLinear the other linear : line object to find intersection.
     * @return the point of contact.
     */
    public Point intersectionlPoint(LineFunc otherLinear) {
        if ((this.intersectOfStraightLines((otherLinear))) != null) {
            return this.intersectOfStraightLines(otherLinear);
        }
        double dSlope = this.getSlope() - otherLinear.getSlope();
        double dConst = otherLinear.constant - this.constant;
        double xValue = dConst / dSlope;
        double yValue = (this.slope * xValue) + this.constant;
        return new Point(xValue, yValue);
    }
    /**
     * Finds the intersection point of two straight lines.
     *
     * @param otherLinear The other linear function to intersect with this linear function.
     * @return The intersection point of the two lines, or null if they do not intersect.
     */
    public Point intersectOfStraightLines(LineFunc otherLinear) {
        if (this.getSlope() * (otherLinear.getSlope()) == VERTICAL_LINES_SLOPE) {
            double xValue = ((-this.getConst()) + otherLinear.getConst())
                    / (this.getSlope() - (otherLinear.getSlope()));
            double yValue = (this.slope * xValue) + this.constant;
            return new Point(xValue, yValue);
        }
        return null;
    }
    /**
     * Calculates the y-coordinate value for a given x-coordinate value on the line.
     *
     * @param x The x-coordinate value for which to calculate the corresponding y-coordinate value.
     * @return The y-coordinate value corresponding to the given x-coordinate value on the line.
     */
    public double yValues(double x) {
        return (this.getSlope() * x + this.getConst());
    }
}