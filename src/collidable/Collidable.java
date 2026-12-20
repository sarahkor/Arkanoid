package collidable;
import geometry.Rectangle;
import geometry.Velocity;
import geometry.Point;
import sprite.Ball;
/**
 * Collidable represents objects that can participate in collisions.
 * It provides methods to retrieve the collision shape and handle collisions.
 */
public interface Collidable {
    /**
     * Returns the collision rectangle representing the shape of the object for collision detection.
     *
     * @return the collision rectangle of the object
     */
    Rectangle getCollisionRectangle();
    /**
     * Notifies the object that a collision occurred at the given collision point
     * with a specified velocity.
     * Calculates and returns the new velocity of this object after the collision.
     *
     * @param collisionPoint   the point where the collision occurred
     * @param currentVelocity  the current velocity of the colliding object
     * @param hitter           the ball that involved on the collision.
     * @return the new velocity expected after the collision
     */
    Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity);
}