package game;
import sprite.Ball;
import sprite.Block;
/**
 * The type Score tracking listener.
 */
public class ScoreTrackingListener implements HitListener {
    private final Counter currentScore;
    /**
     * Instantiates a new Score tracking listener.
     *
     * @param scoreCounter the score counter
     */
    public ScoreTrackingListener(Counter scoreCounter) {
        this.currentScore = scoreCounter;
    }
    /**
     * Gets current score.
     *
     * @return the current score
     */
    public int getCurrentScore() {
        return this.currentScore.getValue();
    }
    /**
     * hitEvent : when the ball destroy a block we add 5 to the score of the player.
     * @param beingHit :the block that  got hit by the ball.
     * @param hitter : the ball that hit the block.
     */
    public void hitEvent(Block beingHit, Ball hitter) {
        this.currentScore.increase(5);
    }
}