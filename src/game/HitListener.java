package game;
import sprite.Block;
import sprite.Ball;
/**
 * The interface Hit listener.
 * This is an interface that defines a method called hitEvent. The classes
 * that implemented that interface needs to listen to hit events between a block and a ball in a game.
 */
public interface HitListener {
    /**
     *hit Event : The classes that implement HitListener need to know when the ball hit
     * any block on the screen (not the bounds of the screen) any class that implement it do something else when
     * the ball hit , in example the blocks removed from the screen.
     *
     * @param beingHit the being hit
     * @param hitter   the hitter
     */
    void hitEvent(Block beingHit, Ball hitter);
}