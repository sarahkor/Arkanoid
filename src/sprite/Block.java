package sprite;
import java.awt.Color;
import biuoop.DrawSurface;
import java.util.ArrayList;
import game.HitListener;
import game.HitNotifier;
import game.Game;
import geometry.Point;
import geometry.Rectangle;
import geometry.Velocity;
import collidable.Collidable;
import java.util.List;
/**
 * Block class represents a rectangular block that can collide with other objects and be drawn on a DrawSurface.
 */
public class Block implements Collidable, Sprite, HitNotifier {
    public static final int INNER_BLOCK_WIDTH = 50;
    private final Rectangle rectangle;
    private final java.awt.Color color;
    private final List<HitListener> hitListeners;
    /**
     * Constructor to create a Block with a given rectangle and color.
     *
     * @param rectangle the rectangle defining the block's shape and position
     * @param color     the color of the block
     */
    public Block(Rectangle rectangle, java.awt.Color color) {
        this.rectangle = rectangle;
        this.color = color;
        this.hitListeners = new ArrayList<>();
    }
    /**
     * Returns the color of the block.
     *
     * @return the color of the block.
     */
    @Override
    public Rectangle getCollisionRectangle() {
        return this.rectangle;
    }
    /**
     * Returns the collision rectangle representing the shape of the block.
     *
     * @return the collision rectangle of the block
     */
    public Color getColor() {
        return color;
    }
    /**
     * Handles a collision with the block at the given collision point and current velocity.
     * Adjusts the velocity of the colliding object based on the block's boundaries.
     *
     * @param collisionPoint   the point where the collision occurred
     * @param currentVelocity  the current velocity of the colliding object
     * @return the new velocity of the colliding object after the collision
     */
    @Override
    public Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity) {
        if (this.rectangle.getLeftLine().isPointOnLine(collisionPoint, this.rectangle.getLeftLine())) {
            currentVelocity = new Velocity(-Math.abs(currentVelocity.getDx()), currentVelocity.getDy());
        }
        if (this.rectangle.getRightLine().isPointOnLine(collisionPoint, this.rectangle.getRightLine())) {
            currentVelocity = new Velocity(Math.abs(currentVelocity.getDx()), currentVelocity.getDy());
        }
        if (this.rectangle.getUpperLine().isPointOnLine(collisionPoint, this.rectangle.getUpperLine())) {
            currentVelocity = new Velocity(currentVelocity.getDx(), -Math.abs(currentVelocity.getDy()));
        }
        if (this.rectangle.getLowerLine().isPointOnLine(collisionPoint, this.rectangle.getLowerLine())) {
            currentVelocity = new Velocity(currentVelocity.getDx(), Math.abs(currentVelocity.getDy()));
        }
        if (!ballColorMatch(hitter)) {
            this.notifyHit(hitter);
            if (this.getCollisionRectangle().getWidth() == INNER_BLOCK_WIDTH) {
                hitter.setColor(this.getColor());
            }
        }
        return currentVelocity;
    }
    /**
     * Draws the block on the given DrawSurface.
     *
     * @param surface the surface on which to draw the block
     */
    @Override
    public void drawOn(DrawSurface surface) {
        surface.setColor(Color.BLACK);
        surface.drawRectangle((int) this.rectangle.getUpperLeft().getX(), (int) this.rectangle.getUpperLeft().getY(),
                (int) this.rectangle.getWidth(), (int) this.rectangle.getHeight());
        surface.setColor(this.color);
        surface.fillRectangle((int) this.rectangle.getUpperLeft().getX(), (int) this.rectangle.getUpperLeft().getY(),
                (int) this.rectangle.getWidth(), (int) this.rectangle.getHeight());
    }
    /**
     * Empty implementation for the Sprite interface method.
     * Blocks do not change over time for now.
     */
    @Override
    public void timePassed() {
    }
    /**
     * Adds this block to the game environment by adding it as both a Sprite and a Collidable.
     *
     * @param g the game to which the block should be added
     */
    public void addToGame(Game g) {
        g.addSprite(this);
        g.addCollidable(this);
    }
    /**
     * Remove from game : the method remove from the game blocks that need to be out.
     *
     * @param game the game : to remove from.
     */
    public void removeFromGame(Game game) {
        game.removeCollidable(this);
        game.removeSprite(this);
    }
    /**
     * Checks if the color of the block matches the color of the specified ball.
     *
     * @param ball the ball whose color is to be compared with this block's color
     * @return true if the colors match, false otherwise
     */
    public boolean ballColorMatch(Ball ball) {
        return (this.getColor().equals(ball.getColor()));
    }
    /**
     * Notify hit : notify that a hit has been occurred.
     *
     * @param hitter the hitter : the ball that hit block.
     */
    private void notifyHit(Ball hitter) {
        // Make a copy of the hitListeners before iterating over them.
        List<HitListener> listeners = new ArrayList<>(this.hitListeners);
        // Notify all listeners about a hit event:
        for (HitListener hl : listeners) {
            hl.hitEvent(this, hitter);
        }
    }
    @Override
    public void addHitListener(HitListener hl) {
        this.hitListeners.add(hl);
    }
    @Override
    public void removeHitListener(HitListener hl) {
        this.hitListeners.remove(hl);
    }
}