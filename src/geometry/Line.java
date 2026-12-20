package geometry;
import java.util.List;
/**
 * the type Line : represents a line between two points.
 */
public class Line {
    public static final double EPSILON = 0.00001;
    private final Point start;
    private final Point end;
    /**
     * Constructs a new line with a given points.
     *
     * @param start : the start point of the line.
     * @param end   : the end point of the line
     */
    public Line(Point start, Point end) {
        this.start = start;
        this.end = end;
    }
    /**
     * constructs a new line with a given points' coordinates.
     * using the previous constructor
     *
     * @param x1 the x coordinate of the start point.
     * @param y1 the y coordinate of the start point.
     * @param x2 the x coordinate of the end point.
     * @param y2 the y coordinate of the end point.
     */
    public Line(double x1, double y1, double x2, double y2) {
        this(new Point(x1, y1), new Point(x2, y2));
    }
    /**
     * length double. calculates the length of a line, using the distance method
     * on the start and end points of the line
     *
     * @return returns the length of the line segment.
     */
    public double length() {
        return this.start.distance(this.end);
    }
    /**
     * Middle point. calculates the middle of the y and x coordinates,
     * and makes a new point using those coordinates
     *
     * @return returns the middle point of the line segment.
     */
    public Point middle() {
        double x = (this.start.getX() + this.end.getX()) / 2;
        double y = (this.start.getY() + this.end.getY()) / 2;
        return new Point(x, y);
    }
    /**
     * Start point.
     *
     * @return Returns the start point of the line
     */
    public Point start() {
        return this.start;
    }
    /**
     * End point.
     *
     * @return Returns the end point of the line.
     */
    public Point end() {
        return this.end;
    }
    /**
     * Gets length.
     *
     * @return returns the length of the line segment.
     */
    public double getLength() {
        return this.start.distance(end);
    }
    /**
     * Is intersecting boolean.A function to check whether two lines intersecting with each other.
     * the function check all odd cases such as collinear and parallel lines.
     *
     * @param other : a line object that we check if our line intersect with
     * @return returns a boolean indicating whether the two line segments intersect or not.
     */
    public boolean isIntersecting(Line other) {
        // case 1 : if a line start or end where the other line ends or start.
        if (this.onlyOnePoint(other) != null) {
            return true;
        }
        //case 2: the line doesn't have a defined slope
        boolean x2Epsilon = Math.abs(this.start().getX() - this.end().getX()) < EPSILON;
        if (x2Epsilon) {
            if (other.start.getX() == other.end.getX()) {
                return this.isPointOnLine(this.start, other) || this.isPointOnLine(this.end, other)
                        || isPointOnLine(other.start, this) || isPointOnLine(other.end, this);
            }
            return this.infinityLines(other) != null;
        }
        boolean xEpsilon = Math.abs(other.start().getX() - other.end().getX()) < EPSILON;
        if (xEpsilon) {
            if (this.start.getX() == this.end.getX()) {
                return this.isPointOnLine(this.start, other) || this.isPointOnLine(this.end, other);
            }
            return other.infinityLines(this) != null;
        }
        // check whether the lines lie on each other, which means they have infinite intersection points
        if (this.isOverlap(other)) {
            return true;
        }
        LineFunc lineOne = new LineFunc(this.start, this.end);
        LineFunc lineOTwo = new LineFunc(other.start, other.end);
        boolean incEpsilon = Math.abs(lineOne.getSlope() - lineOTwo.getSlope()) < EPSILON;
        boolean cons = lineOne.getConst() - lineOTwo.getConst() < EPSILON;
        // if the lines are parallel
        if (incEpsilon && !(cons)) {
            return false;
        }
        Point intersectP = lineOne.intersectionlPoint(lineOTwo);
        // check if it really on the line between the given points.
        return isPointOnLine(intersectP, this) && isPointOnLine(intersectP, other);
    }
    /**
     * Checks if a given point lies on the given line segment.
     *
     * @param p1   The point to check.
     * @param line The line segment to check if the point is on it.
     * @return true if the point lies on the line segment, false otherwise.
     */
    public boolean isPointOnLine(Point p1, Line line) {
        if (line.start.getX() < line.end.getX() || equalsDoubles(line.start.getX(), line.end.getX())) {
            if ((line.start.getX() < p1.getX() || equalsDoubles(line.start.getX(), p1.getX())) && (p1.getX()
                    < line.end.getX()
                    || equalsDoubles(p1.getX(), line.end.getX()))) {
                double min = Math.min(line.start.getY(), line.end.getY());
                double max = Math.max(line.start.getY(), line.end.getY());
                return (min < p1.getY() || equalsDoubles(p1.getY(), min)) && (p1.getY() < max
                        || equalsDoubles(p1.getY(), max));
            }
        } else {
            if ((line.end.getX() < p1.getX() || equalsDoubles(line.end.getX(), p1.getX())) && (p1.getX()
                    < line.start.getX()
                    || equalsDoubles(line.start.getX(), p1.getX()))) {
                double min = Math.min(line.start.getY(), line.end.getY());
                double max = Math.max(line.start.getY(), line.end.getY());
                return (min < p1.getY() || equalsDoubles(p1.getY(), min)) && (p1.getY() < max
                        || equalsDoubles(p1.getY(), max));
            }
        }
        return false;
    }
    /**
     * Checks if this line is equal to another line, considering a small epsilon value for comparing
     * floating-point coordinates to handle numerical imprecision's.
     *
     * @param other The other line to compare with.
     * @return true if the lines are equal, false otherwise.
     */
    public boolean equals(Line other) {
        boolean xStart = Math.abs(this.start().getX() - other.start().getX()) < EPSILON;
        boolean yStart = Math.abs(this.start().getY() - other.start().getY()) < EPSILON;
        boolean xEnd = Math.abs(this.end().getX() - other.end().getX()) < EPSILON;
        boolean yEnd = Math.abs(this.end().getY() - other.end().getY()) < EPSILON;
        boolean xStartRev = Math.abs(other.end().getX() - this.start().getX()) < EPSILON;
        boolean yStartRev = Math.abs(other.end().getY() - this.start().getY()) < EPSILON;
        boolean xEndRev = Math.abs(other.start().getX() - this.end().getX()) < EPSILON;
        boolean yEndRev = Math.abs(other.start().getY() - this.end().getY()) < EPSILON;
        if (xStart && yStart && xEnd && yEnd) {
            return true;
        }
        return xStartRev && yStartRev && yEndRev && xEndRev;
    }
    /**
     * Finds the intersection point between this line and another line.
     *
     * @param other The other line to find the intersection with.
     * @return The intersection point if the lines intersect,
     * or null if they do not intersect or if there are infinite intersection points.
     */
    public Point intersectionWith(Line other) {
        //if the lines do not intersect then there is no intersection point.
        if (!(this.isIntersecting(other))) {
            return null;
        }
        // if the lines are the same lines, there are infinite intersection points, therefor it returns null
        if (this.equals(other)) {
            return null;
        }
        // if the lines have one intersection point in the edges of the lines
        if (this.onlyOnePoint(other) != null) {
            return this.onlyOnePoint(other);
        }
        // if x = const. slope does not defined
        boolean xEpsilon = Math.abs(this.start.getX() - this.end.getX()) < EPSILON;
        if (xEpsilon) {
            return this.infinityLines(other);
        }
        boolean xEndEpsilon = Math.abs(other.start.getX() - other.end.getX()) < EPSILON;
        if (xEndEpsilon) {
            return other.infinityLines(this);
        }
        if (isOverlap(other)) {
            return null;
        }
        // Calculate the linear functions for each line
        LineFunc lineOne = new LineFunc(this.start, this.end);
        String lineStrOne = lineOne.stringLinearFunc();
        LineFunc lineOTwo = new LineFunc(other.start, other.end);
        String lineStrTwo = lineOTwo.stringLinearFunc();
        // Check if the slopes of the lines are equal (parallel lines)
        boolean slopeEpsilon = Math.abs(lineOne.getSlope() - lineOTwo.getSlope()) < EPSILON;
        /*if the linear function are the same the only option for point of contact is the case we already checked :
        if one of the lines continues the other one. */
        if (lineStrOne.equals(lineStrTwo)) {
            return null;
        }
        /*
         if the slopes are the same and the linear functions are not, the lines are parallel
         and there is no intersection point for sure (not the same const).
        */
        if (slopeEpsilon) {
            return null;
        }
        // Find the intersection point between the lines
        if (this.isIntersecting(other)) {
            return lineOne.intersectionlPoint(lineOTwo);
        }
        return null;
    }
    /**
     * Checks if two lines overlap, i.e., share a common segment.
     *
     * @param lineTwo The other line to check for overlap with.
     * @return true if the lines overlap, false otherwise.
     */
    public boolean isOverlap(Line lineTwo) {
        //checks if only one point : if so there is no infinity point of contact.
        Point p = this.onlyOnePoint(lineTwo);
        if (p != null) {
            return false;
        }
        //// The case where the line is vertical to the x-axis
        if (Point.equalsDoubles(this.start.getY(), this.end.getY())) {
            return verticalToAxisX(this, lineTwo);
        }
        if (Point.equalsDoubles(lineTwo.start.getY(), lineTwo.end.getY())) {
            return verticalToAxisX(lineTwo, this);
        }
        LineFunc lineOne = new LineFunc(this.start, this.end);
        String lineStrOne = lineOne.stringLinearFunc();
        LineFunc lineOTwo = new LineFunc(lineTwo.start, lineTwo.end);
        String lineStrTwo = lineOTwo.stringLinearFunc();
        if (!(lineStrOne.equals(lineStrTwo))) {
            return false;
        }
        //if there is infinity points of contact for sure at least one of the points
        // (start or end) is on the other one.
        return this.isPointOnLine(end, lineTwo) || this.isPointOnLine(start, lineTwo)
                || isPointOnLine(lineTwo.start, this) || isPointOnLine(lineTwo.end, this);
    }
    /**
     * Vertical to axis x boolean.
     *
     * @param lineOne the line one:line to check.
     * @param lineTwo the line two:line to check.
     * @return the boolean : return true if there is a point of contact else false.
     */
    public boolean verticalToAxisX(Line lineOne, Line lineTwo) {
        if (Point.equalsDoubles(lineTwo.start.getY(), lineTwo.end.getY())) {
            if (Point.equalsDoubles(lineTwo.start.getY(), lineOne.start.getY())) {
                //checks if the start or end points of one of the lines are on the other line.
                return isPointOnLine(lineOne.start, lineTwo) || isPointOnLine(lineOne.end, lineTwo)
                        || isPointOnLine(lineTwo.start, lineOne) || isPointOnLine(lineTwo.end, lineOne);
            }
        }
        return false;
    }
    /**
     * Finds the intersection point of two lines when they are both vertical to each other or parallel to the y-axis.
     *
     * @param other The other line to find the intersection point with.
     * @return The intersection point if it exists, or null if the lines do not intersect.
     */
    public Point infinityLines(Line other) {
        //checks for the case that the lines are vertical to each other.And to the axis.
        if (Point.equalsDoubles(other.start.getY(), other.end.getY())) {
            return this.verticalXAndY(other);
        }
        //the line is a point.
        if (this.start.equals(this.end)) {
            if (isPointOnLine(this.start, other)) {
                return this.start;
            }
        }
        //other line is a point.
        if (other.start.equals(other.end)) {
            if (isPointOnLine(other.start, this)) {
                return other.start;
            }
        }
        //both verticals to y-axis.
        if (Point.equalsDoubles(other.start.getX(), other.end.getX())) {
            if (this.isPointOnLine(this.start, other) || this.isPointOnLine(this.end, other)
                    || isPointOnLine(other.start, this) || isPointOnLine(other.end, this)) {
                return null;
            }
        }
        //only one is vertical to the y-axis.
        LineFunc otherFunc = new LineFunc(other.start, other.end);
        double yValue = otherFunc.yValues(this.start.getX());
        if (!Point.equalsDoubles(other.start.getX(), other.end.getX())) {
            Point intersectionPoint = new Point(this.start.getX(), yValue);
            if (isPointOnLine(intersectionPoint, other) && isPointOnLine(intersectionPoint, this)) {
                return intersectionPoint;
            } else {
                return null;
            }
        } else if (!Point.equalsDoubles(this.start.getX(), other.start.getX())) {
            return null;
        }
        return null;
    }
    /**
     * Checks if two lines have exactly one point of intersection.
     *
     * @param other The other line to check for intersection with this line.
     * @return The point of intersection if it exists and is unique, or null otherwise.
     */
    public Point onlyOnePoint(Line other) {
        //the line is a point
        if (this.start.equals(this.end) && isPointOnLine(this.start, other)) {
            return this.start;
        }
        //the line is a point
        if (other.start.equals(other.end) && isPointOnLine(other.start, this)) {
            return other.start;
        }
        if (other.isPointOnLine(other.start, this) && this.isPointOnLine(other.end, this)) {
            return null;
        }
        if (this.isPointOnLine(this.start, other) && this.isPointOnLine(this.end, other)) {
            return null;
        }
        // both lines are vertical to x-axis.
        if (Point.equalsDoubles(this.start.getY(), this.end.getY()) && Point.equalsDoubles(other.start.getY(),
                other.end.getY())) {
            if (this.start.equals(other.start) || this.start.equals(other.end)) {
                return this.start;
            }
            if (this.end.equals(other.start) || this.end.equals(other.end)) {
                return this.end;
            }
        }
        //one line continues the other one
        Point max1;
        Point min1;
        Point max2;
        Point min2;
        //finds the min and max point by y value.
        if (this.start.getY() > this.end.getY()) {
            max1 = this.start;
            min1 = this.end;
        } else {
            max1 = this.end;
            min1 = this.start;
        }
        if (other.start.getY() > other.end.getY()) {
            max2 = other.start;
            min2 = other.end;
        } else {
            max2 = other.end;
            min2 = other.start;
        }
        boolean xEpsilon = Math.abs(max2.getX() - min1.getX()) < EPSILON;
        boolean yEpsilon = Math.abs(max2.getY() - min1.getY()) < EPSILON;
        //checks for the same point.
        if (xEpsilon && yEpsilon) {
            return min1;
        }
        boolean x2Epsilon = Math.abs(max1.getX() - min2.getX()) < EPSILON;
        boolean y2Epsilon = Math.abs(max1.getY() - min2.getY()) < EPSILON;
        //checks for the same point.
        if (x2Epsilon && y2Epsilon) {
            return max1;
        }
        return null;
    }
    /**
     * finds if an X value is on the line.
     *
     * @param n    the n: value to check if between the x values.
     * @param line the line
     * @return the boolean : return true if the x value is on the line.
     */
    public Boolean xValueOnTheLine(double n, Line line) {
        if (line.start.getX() <= line.end.getX()) {
            return line.start.getX() <= n && n <= line.end.getX();
        } else if (line.start.getX() >= line.end.getX()) {
            return line.start.getX() >= n && n >= line.end.getX();
        }
        return false;
    }
    /**
     * finds if a Y value is on the line.
     *
     * @param n    the n: value to check if between the y values.
     * @param line the line
     * @return the boolean : return true if the y value is on the line.
     */
    public Boolean yValueOnTheLine(double n, Line line) {
        if (line.start.getY() <= line.end.getY()) {
            return line.start.getY() <= n && n <= line.end.getY();
        } else if (line.start.getY() >= line.end.getY()) {
            return line.start.getY() >= n && n >= line.end.getY();
        }
        return false;
    }
    /**
     * Determines if two doubles are equal within a certain epsilon.
     *
     * @param one : the first number to compare.
     * @param two :the second number to compare.
     * @return true if the difference between a and b is less than or equal to epsilon, false otherwise.
     */
    public static boolean equalsDoubles(double one, double two) {
        return Math.abs(one - two) < EPSILON;
    }
    /**
     * Calculates the point at which this line (parallel to x-axis) intersects with another.
     * line that is parallel to the y-axis.
     *
     * @param other the other line, which must be parallel to the y-axis
     * @return the point of intersection, or null if the lines do not intersect
     */
    public Point verticalXAndY(Line other) {
        if (xValueOnTheLine(this.start.getX(), other)) {
            if (yValueOnTheLine(other.start.getY(), this)) {
                return new Point(this.start.getX(), other.start.getY());
            }
        }
        return null;
    }
    /**
     * Finds the closest intersection point to the start of the line with a given rectangle.
     * If this line does not intersect with the rectangle, returns null.
     *
     * @param rect the rectangle with which intersection points are checked
     * @return the closest intersection point to the start of the line, or null if no intersection
     */
    public Point closestIntersectionToStartOfLine(Rectangle rect) {
        double minDistance = -1;
        Point minDistancePoint = null;
        List<Point> intersList = rect.intersectionPoints(this);
        for (Point point : intersList) {
            if (point == null) {
                continue;
            }
            double distance = point.distance(this.start);
            if (minDistancePoint == null || distance <= minDistance) {
                minDistance = distance;
                minDistancePoint = point;
            }
        }
        return minDistancePoint;
    }
}