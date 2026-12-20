package sprite;
import geometry.Velocity;
import geometry.Point;
import geometry.Rectangle;
import geometry.Line;
import game.HitListener;
import game.HitNotifier;
import game.GameEnvironment;
import game.Game;
import collidable.CollisionInfo;
import java.awt.Color;
import biuoop.DrawSurface;
import java.util.ArrayList;
import java.util.List;
/**
 * The type Ball. a moving represented by center point, radius and color
 */
public class Ball implements Sprite, HitNotifier {
    // Fields
    private Point center;
    private final int radius;
    private java.awt.Color color;
    private Velocity velocity;
    private GameEnvironment gameEnvironment;
    private final List<HitListener> hitListeners;
    /**
     * constructor.
     *
     * @param center the center : center point of the ball
     * @param r      the radius : size of the ball.
     * @param color  the color : given color.
     * @param gameEnvironment the environment where the ball will be played
     */
    public Ball(Point center, int r, java.awt.Color color, GameEnvironment gameEnvironment) {
        this.center = center;
        this.radius = r;
        this.color = color;
        this.gameEnvironment = gameEnvironment;
        this.hitListeners = new ArrayList<>();
    }
    /**
     * Constructor Overloading.
     *
     * @param x      the x value of the center point.
     * @param y      the y value of the center point.
     * @param radius the radius.
     * @param color  the color.
     * @param gameEnvironment the environment where the ball will be played
     */
    public Ball(int x, int y, int radius, Color color, GameEnvironment gameEnvironment) {
        this(new Point(x, y), radius, color, gameEnvironment);
    }
    // accessors
    /**
     * Returns the x-coordinate of the center of the ball as an integer.
     *
     * @return The x-coordinate of the center.
     */
    public int getX() {
        return (int) this.center.getX();
    }
    /**
     * Returns the y-coordinate of the center of the ball as an integer.
     *
     * @return The y-coordinate of the center.
     */
    public int getY() {
        return (int) this.center.getY();
    }
    /**
     * Returns the radius of the ball.
     *
     * @return the radius of the ball.
     */
    public int getSize() {
        return this.radius;
    }
    /**
     * Returns the color of the ball.
     *
     * @return The color of the ball.
     */
    public java.awt.Color getColor() {
        return this.color;
    }
    /**
     * Sets the velocity of the object.
     *
     * @param v The velocity to be set.
     */
    public void setVelocity(Velocity v) {
        this.velocity = v;
    }
    /**
     * Sets the game environment where the ball will interact with collidables.
     *
     * @param gameEnvironment The game environment to be set.
     */
    public void setGameEnvironment(GameEnvironment gameEnvironment) {
        this.gameEnvironment = gameEnvironment;
    }
    /**
     * Sets the color of the ball.
     *
     * @param color The color to be set.
     */
    public void setColor(Color color) {
        this.color = color;
    }
    /**
     * Returns the game environment where the ball interacts with collidables.
     *
     * @return The game environment of the ball.
     */
    public GameEnvironment getGameEnvironment() {
        return this.gameEnvironment;
    }
    /**
     * Sets velocity.
     *
     * @param dx the dx: delta x
     * @param dy the dy:delta y.
     */
    public void setVelocity(double dx, double dy) {
        this.velocity = new Velocity(dx, dy);
    }
    /**
     * Gets velocity.
     *
     * @return the velocity of the ball.
     */
    public Velocity getVelocity() {
        return this.velocity;
    }
    /**
     * Draws the ball on the provided DrawSurface.
     *
     * @param surface The DrawSurface on which the ball will be drawn.
     */
    public void drawOn(DrawSurface surface) {
        surface.setColor(this.color);
        surface.fillCircle((int) this.center.getX(), (int) this.center.getY(), this.radius);
    }
    /**
     * Moves the ball by one step, based on its current velocity, and ensures that
     * the ball stays within the bounds of the playing area. If the ball is getting
     * close to any of the bounds, its position is adjusted so that it appears to be
     * bouncing off the wall, and its velocity is changed to ensure that it changes
     * direction, in the next time we call the method. If the ball is not close to any bounds,
     * it is moved by applying its velocity to its current position.
     */
    public void moveOneStep() {
        // Check if the ball has a velocity
        if (velocity == null) {
            return;
        }
        // Compute the ball's next position
        Point nextPosition = velocity.applyToPoint(center);
        // Create a line segment representing the ball's movement
        Line movement = new Line(center, nextPosition);
        // Check if the ball will collide with anything in its path
        CollisionInfo collision = gameEnvironment.getClosestCollision(movement);
        if (collision == null) {
            // If there is no collision, move the ball to its next position
            center = nextPosition;
        } else {
            Point collisionPoint = collision.collisionPoint();
            Rectangle rec = collision.collisionObject().getCollisionRectangle();
            int collLine = rec.getIntersectionLine(collisionPoint);
            // checks where the ball hit the object and adjust the center.
            if (collLine == Rectangle.LEFT) {
                this.center = new Point(rec.getUpperLeft().getX() - this.radius, collisionPoint.getY());
            } else if (collLine == Rectangle.RIGHT) {
                this.center = new Point(rec.getUpperRight().getX() + this.radius, collisionPoint.getY());
            } else if (collLine == Rectangle.UPPER) {
                this.center = new Point(collisionPoint.getX(), rec.getUpperLeft().getY() - this.radius);
            } else {
                this.center = new Point(collisionPoint.getX(), rec.getLowerLeft().getY() + this.radius);
            }
            // update the velocity by the hit method.
            this.velocity = collision.collisionObject().hit(this, collisionPoint, velocity);
        }
    }
    /**
     * Notifies the ball that a unit of time has passed.
     * Moves the ball by one step in its current velocity.
     */
    @Override
    public void timePassed() {
        this.moveOneStep();
    }
    /**
     * Adds this ball to the game by adding it as a sprite.
     *
     * @param g the game to which the ball should be added
     */
    public void addToGame(Game g) {
        g.addSprite(this);
    }
    /**
     * Add hit listener. add a listener to the ball.
     *
     * @param hl the hl
     */
    @Override
    public void addHitListener(HitListener hl) {
        this.hitListeners.add(hl);
    }
    /**
     * Remove hit listener.
     *
     * @param hl the hl : Remove the listener from the list of listeners to hit events.
     */
    @Override
    public void removeHitListener(HitListener hl) {
        this.hitListeners.remove(hl);
    }
    /**
     * Remove from game. Removes a ball from the game.
     *
     * @param g the g : the game object that the balls need to be removed from (from the lists
     *          contains the information about object in the game).
     */
    public void removeFromGame(Game g) {
        g.removeSprite(this);
    }
    /**
     * Notify hit : notify that a hit has been occurred.
     *
     * @param hitter the hitter : the ball that hit block.
     */
    public void notifyHit(Ball hitter) {
        // Make a copy of the hitListeners before iterating over them.
        List<HitListener> listeners = new ArrayList<>(this.hitListeners);
        // Notify all listeners about a hit event:
        for (HitListener hl : listeners) {
            hl.hitEvent(null, hitter);
        }
    }
}