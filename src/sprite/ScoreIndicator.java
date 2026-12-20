package sprite;
import java.awt.Color;
import biuoop.DrawSurface;
import game.Counter;
/**
 * The type Score indicator: Is in charge to show the score of the game.
 */
public class ScoreIndicator implements Sprite {
    private final Counter points;
    /**
     * constructor creating a new Score Indicator.
     *
     * @param points the points : counter that tells how many points we got.
     */
    public ScoreIndicator(Counter points) {
        this.points = points;
    }
    @Override
    public void drawOn(DrawSurface d) {
        Color white = new Color(255, 255, 255);
        d.setColor(white);
        d.fillRectangle(0, 0, 800, 20);
        d.setColor(Color.BLACK);
        d.drawText(350, 15, "Score: " + this.points.getValue(), 12);
    }
    @Override
    public void timePassed() {
    }
}