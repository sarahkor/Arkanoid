package geometry;
import java.util.ArrayList;
import java.util.List;
/**
 * The Rectangle class represents a rectangle defined by an upper-left corner point,
 * width, and height.
 */
public class Rectangle {
    /**
     * The constant LEFT : if the ball hits the left wall.
     */
    public static final int LEFT = 1, /**
     * The Right.:  if the ball hits the right wall.
     */
    RIGHT = 2, /**
     * The Upper :  if the ball hits the top wall.
     */
    UPPER = 3, /**
     * The Lower : if the ball hits the lower wall.
     */
    LOWER = 4;
    public static final int FAIL = -1;
    private final double width;
    private final double height;
    private final Point upperLeft;
    private Point upperRight;
    private Point lowerLeft;
    private Point lowerRight;
    private Line leftLine;
    private Line rightLine;
    private Line upperLine;
    private Line lowerLine;
    /**
     * Constructs a new rectangle with the specified upper-left corner, width, and height.
     *
     * @param upperLeft the upper-left corner point of the rectangle
     * @param width the width of the rectangle
     * @param height the height of the rectangle
     */
    public Rectangle(Point upperLeft, double width, double height) {
        this.upperLeft = upperLeft;
        this.width = width;
        this.height = height;
        this.setPoints();
        this.setLines();
    }
    /**
     * Sets the corner points of the rectangle. it calculates the points based on the upper left point,
     * height and width of the rectangle.
     */
    public void setPoints() {
        this.upperRight = new Point(this.upperLeft.getX() + this.width, this.upperLeft.getY());
        this.lowerLeft = new Point(this.upperLeft.getX(), this.upperLeft.getY() + this.height);
        this.lowerRight = new Point(this.upperLeft.getX() + this.width, this.upperLeft.getY() + this.height);
    }
    /**
     * Sets the lines representing the edges of the rectangle.
     */
    public void setLines() {
        this.upperLine = new Line(this.upperLeft, this.upperRight);
        this.lowerLine = new Line(this.lowerLeft, this.lowerRight);
        this.leftLine = new Line(this.upperLeft, this.lowerLeft);
        this.rightLine = new Line(this.upperRight, this.lowerRight);
    }
    /**
     * Returns a list of intersection points between this rectangle and a specified line.
     *
     * @param line the line to check for intersection with the rectangle's edges
     * @return a list of intersection points (possibly empty) with the specified line
     */
    public java.util.List<Point> intersectionPoints(Line line) {
        List<Point> intersList = new ArrayList<>();
        intersList.add(line.intersectionWith(this.upperLine));
        intersList.add(line.intersectionWith(this.lowerLine));
        intersList.add(line.intersectionWith(this.leftLine));
        intersList.add(line.intersectionWith(this.rightLine));
        return intersList;
    }
    /**
     * Returns the width of the rectangle.
     *
     * @return the width of the rectangle
     */
    public double getWidth() {
        return this.width;
    }
    /**
     * Returns the height of the rectangle.
     *
     * @return the height of the rectangle
     */
    public double getHeight() {
        return this.height;
    }
    /**
     * Returns the upper-left corner point of the rectangle.
     *
     * @return the upper-left corner point of the rectangle
     */
    public Point getUpperLeft() {
        return this.upperLeft;
    }
    /**
     * Returns the upper-right corner point of the rectangle.
     *
     * @return the upper-right corner point of the rectangle
     */
    public Point getUpperRight() {
        return this.upperRight;
    }
    /**
     * Returns the lower-left corner point of the rectangle.
     *
     * @return the lower-left corner point of the rectangle
     */
    public Point getLowerLeft() {
        return this.lowerLeft;
    }
    /**
     * Returns the lower-right corner point of the rectangle.
     *
     * @return the lower-right corner point of the rectangle
     */
    public Point getLowerRight() {
        return this.lowerRight;
    }
    /**
     * Returns the line representing the left edge of the rectangle.
     *
     * @return the line representing the left edge of the rectangle
     */
    public Line getLeftLine() {
        return leftLine;
    }
    /**
     * Returns the line representing the right edge of the rectangle.
     *
     * @return the line representing the right edge of the rectangle
     */
    public Line getRightLine() {
        return rightLine;
    }
    /**
     * Returns the line representing the upper edge of the rectangle.
     *
     * @return the line representing the upper edge of the rectangle
     */
    public Line getUpperLine() {
        return upperLine;
    }
    /**
     * Returns the line representing the lower edge of the rectangle.
     *
     * @return the line representing the lower edge of the rectangle
     */
    public Line getLowerLine() {
        return lowerLine;
    }
    /**
     * Gets intersection line.
     *
     * @param intersectionPoint the intersection point between the ball to the rectangle.
     * @return the intersection line : number that represent the line that the line intersect with.
     */
    public int getIntersectionLine(Point intersectionPoint) {
        if (this.leftLine.isPointOnLine(intersectionPoint, this.leftLine)) {
            return LEFT;
        }
        if (this.rightLine.isPointOnLine(intersectionPoint, this.rightLine)) {
            return RIGHT;
        }
        if (this.upperLine.isPointOnLine(intersectionPoint, this.upperLine)) {
            return UPPER;
        }
        if (this.lowerLine.isPointOnLine(intersectionPoint, this.lowerLine)) {
            return LOWER;
        }
        return FAIL;
    }
}