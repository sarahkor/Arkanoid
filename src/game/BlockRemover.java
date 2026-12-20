package game;
import sprite.Block;
import sprite.Ball;
/**
 * The type BlockRemover: responsible for removing blocks from the game
 * when a ball hits them, and updating the count of remaining blocks.
 */
public class BlockRemover implements HitListener {
    private final Game game;
    private final Counter remainingBlocks;
    /**
     * Instantiates a new Block remover.
     *
     * @param game          the game
     * @param remainingBlocks the remaining blocks
     */
    public BlockRemover(Game game, Counter remainingBlocks) {
        this.game = game;
        this.remainingBlocks = remainingBlocks;
    }
    /**
     * Gets counter.
     *
     * @return the counter
     */
    public Counter getCounter() {
        return this.remainingBlocks;
    }
    /**
     * hitEvent : the method removes the blocks when they got hit by the ball.
     *
     * @param beingHit : the block that got hit by the ball.
     * @param hitter   : the ball that hit the block.
     */
    public void hitEvent(Block beingHit, Ball hitter) {
        beingHit.removeHitListener(this);
        beingHit.removeFromGame(game);
    }
}