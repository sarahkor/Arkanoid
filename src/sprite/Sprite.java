package sprite;
import biuoop.DrawSurface;
/**
 * The Sprite interface represents an object that can be drawn on a DrawSurface
 * and can update its state based on elapsed time.
 */
public interface Sprite {
    /**
     * Draws the sprite on the specified DrawSurface.
     *
     * @param d the DrawSurface onto which the sprite will be drawn
     */
    void drawOn(DrawSurface d);
    /**
     * Notifies the sprite that a unit of time has passed.
     * This method is typically called repeatedly by a game loop to update
     * the sprite's state based on elapsed time.
     */
    void timePassed();
}