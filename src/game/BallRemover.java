package game;
import sprite.Block;
import sprite.Ball;
/**
 * The type BallRemover: responsible for removing balls from the game
 * when they hit the death block and updating the count of remaining balls.
 */
public class BallRemover implements HitListener {
    private final Counter remainingBalls;
    private final Game game;
    /**
     * constructor for the ball remove class.
     *
     * @param game the game : the object game that runs the game and hold the information
     *             about each object.
     * @param ballsCounter the balls counter : the number of the balls still in play.
     */
    public BallRemover(Game game, Counter ballsCounter) {
        this.game = game;
        this.remainingBalls = ballsCounter;
    }
    /**
     * Gets counter.
     *
     * @return the counter : number of balls still in play.
     */
    public Counter getCounter() {
        return this.remainingBalls;
    }
    /**
     * Handles the event when a ball hits a block.
     * Decreases the count of remaining balls by one, removes this listener from the hitter,
     * and removes the hitter from the game.
     *
     * @param beingHit the block that is being hit by the ball
     * @param hitter the ball that hits the block
     */
    @Override
    public void hitEvent(Block beingHit, Ball hitter) {
        this.remainingBalls.decrease(1);
        hitter.removeHitListener(this);
        hitter.removeFromGame(game);
    }
}
