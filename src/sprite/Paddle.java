package sprite;
import java.awt.Color;
import biuoop.DrawSurface;
import biuoop.KeyboardSensor;
import geometry.Velocity;
import geometry.Point;
import geometry.Rectangle;
import game.Game;
import collidable.Collidable;
/**
 * The Paddle class represents a paddle object in a game, which is controlled by the player
 * using a keyboard. It implements both the Sprite and Collidable interfaces.
 */
public class Paddle implements Sprite, Collidable {
    /**
     * The left boundary where the paddle stops moving leftwards.
     */
    public static final int LEFT_BLOCK = 20;
    /**
     * The right boundary where the paddle stops moving rightwards.
     */
    public static final int RIGHT_BLOCK = 780;
    private final biuoop.KeyboardSensor keyboard;
    private final Color color;
    private Rectangle rectangle;
    private final int paddleSpeed;
    /**
     * Constructs a paddle with a given rectangle, color, keyboard sensor, and paddle speed.
     *
     * @param rectangle the rectangle representing the paddle's position and size
     * @param color the color of the paddle
     * @param keyboard the keyboard sensor used to control the paddle
     * @param paddleSpeed the speed at which the paddle moves
     */
    public Paddle(Rectangle rectangle, Color color, KeyboardSensor keyboard, int paddleSpeed) {
        this.rectangle = rectangle;
        this.color = color;
        this.keyboard = keyboard;
        this.paddleSpeed = paddleSpeed;
    }
    /**
     * Returns the speed of the paddle.
     *
     * @return the speed of the paddle
     */
    public int getPaddleSpeed() {
        return this.paddleSpeed;
    }
    /**
     * Returns the color of the paddle.
     *
     * @return the color of the paddle
     */
    public Color getColor() {
        return this.color;
    }
    /**
     * Returns the keyboard sensor associated with the paddle.
     *
     * @return the keyboard sensor associated with the paddle
     */
    public KeyboardSensor getKeyboard() {
        return this.keyboard;
    }
    /**
     * Returns the rectangle representing the paddle's position and size.
     *
     * @return the rectangle representing the paddle
     */
    public Rectangle getRectangle() {
        return this.rectangle;
    }
    /**
     * Moves the paddle to the left by its paddle speed.
     * If the paddle reaches the left block boundary, it wraps around to the right.
     */
    public void moveLeft() {
        // if the paddle reached to the left bound
        if (this.rectangle.getUpperLeft().getX() <= LEFT_BLOCK) {
            // move it to the right bound
            this.rectangle = new Rectangle(new Point(RIGHT_BLOCK - this.rectangle.getWidth(),
                    rectangle.getUpperLeft().getY()), this.rectangle.getWidth(), this.rectangle.getHeight());
        }
        this.rectangle = new Rectangle(new Point(rectangle.getUpperLeft().getX() - this.paddleSpeed,
                rectangle.getUpperLeft().getY()), this.rectangle.getWidth(), this.rectangle.getHeight());
    }
    /**
     * Moves the paddle to the right by its paddle speed.
     * If the paddle reaches the right block boundary, it wraps around to the left.
     */
    public void moveRight() {
        // if the paddle reached to the right bound
        if (this.rectangle.getUpperRight().getX() >= RIGHT_BLOCK) {
            //move it to the left bound
            this.rectangle = new Rectangle(new Point(LEFT_BLOCK,
                    rectangle.getUpperLeft().getY()), this.rectangle.getWidth(), this.rectangle.getHeight());
        }
        this.rectangle = new Rectangle(new Point(this.rectangle.getUpperLeft().getX() + this.paddleSpeed,
                this.rectangle .getUpperLeft().getY()), this.rectangle.getWidth(), this.rectangle.getHeight());
    }
    /**
     * Implements the timePassed method of the Sprite interface.
     * Moves the paddle left or right based on keyboard input.
     */
    @Override
    public void timePassed() {
        if ((keyboard.isPressed(KeyboardSensor.LEFT_KEY)) || (keyboard.isPressed("a"))) {
            this.moveLeft();
        }
        if ((keyboard.isPressed(KeyboardSensor.RIGHT_KEY)) || (keyboard.isPressed("d"))) {
            this.moveRight();
        }
    }
    /**
     * Implements the drawOn method of the Sprite interface.
     * Draws the paddle on the given DrawSurface.
     *
     * @param d the DrawSurface onto which the paddle will be drawn
     */
    @Override
    public void drawOn(DrawSurface d) {
        d.setColor(Color.BLACK);
        d.drawRectangle((int) this.rectangle.getUpperLeft().getX(), (int) this.rectangle.getUpperLeft().getY(),
                (int) this.rectangle.getWidth(), (int) this.rectangle.getHeight());
        d.setColor(this.color);
        d.fillRectangle((int) this.rectangle.getUpperLeft().getX(), (int) this.rectangle.getUpperLeft().getY(),
                (int) this.rectangle.getWidth(), (int) this.rectangle.getHeight());
    }
    /**
     * Implements the getCollisionRectangle method from the Collidable interface.
     * Returns the rectangle representing the paddle's collision boundaries.
     *
     * @return the collision rectangle of the paddle
     */
    @Override
    public Rectangle getCollisionRectangle() {
        return this.rectangle;
    }
    /**
     * Implements the hit method from the Collidable interface.
     * Handles the paddle's reaction to collisions with other objects.
     *
     * @param collisionPoint   the point of collision
     * @param currentVelocity  the current velocity before the collision
     * @return the new velocity of the object after the collision
     */
    @Override
    public Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity) {
        // part the paddle into 5 regions
        double paddleRegion = (this.rectangle.getWidth()) / 5;
        double collisionPointX = collisionPoint.getX();
        double collisionPointY = collisionPoint.getY();
        double upperLeftX = this.rectangle.getUpperLeft().getX();
        double speed = Math.sqrt(currentVelocity.getDx() * currentVelocity.getDx() + currentVelocity.getDy()
                * currentVelocity.getDy());
            // the left most region
            if (collisionPointX <= paddleRegion + upperLeftX) {
                return Velocity.fromAngleAndSpeed(300, speed);
            }
            // the left middle region
            if ((collisionPointX > paddleRegion + upperLeftX) && (collisionPointX <= (paddleRegion * 2 + upperLeftX))) {
                return Velocity.fromAngleAndSpeed(330, speed);
            }
            //the right middle region
            if ((collisionPointX > paddleRegion * 3 + upperLeftX)
                    && (collisionPointX <= paddleRegion * 4 + upperLeftX)) {
                return Velocity.fromAngleAndSpeed(30, speed);
            }
            //the right most region
            if ((collisionPointX > paddleRegion * 4 + upperLeftX)
                    && (collisionPointX <= paddleRegion * 5 + upperLeftX)) {
                return Velocity.fromAngleAndSpeed(60, speed);
            }
            // else: the middle region
            return Velocity.fromAngleAndSpeed(0, speed);
    }
    /**
     * Adds the paddle to the game by registering it as a sprite and collidable.
     *
     * @param g the game in which the paddle is added
     */
    public void addToGame(Game g) {
        //add the paddle to the sprites
        g.addSprite(this);
        //add the paddle to the collidable
        g.addCollidable(this);
    }
}