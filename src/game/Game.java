package game;
import biuoop.GUI;
import biuoop.Sleeper;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import biuoop.DrawSurface;
import sprite.Block;
import sprite.Ball;
import sprite.Sprite;
import sprite.SpriteCollection;
import sprite.Paddle;
import sprite.ScoreIndicator;
import geometry.Velocity;
import geometry.Point;
import geometry.Rectangle;
import collidable.Collidable;
/**
 * The Game class initializes and runs the Arkanoid game.
 * It manages sprites, collidables, and game environment, and controls the game's animation loop.
 */
public class Game {
    public static final int SCREEN_WIDTH = 800;
    public static final int SCREEN_HEIGHT = 600;
    public static final int CENTER_POINT = 400;
    public static final int SCREEN_START = 0;
    public static final int BLOCK_HEIGHT = 20;
    public static final int BLOCK_WIDTH = 50;
    public static final int DEATH_BLOCK_HEIGHT = 2;
    public static final int PADDLE_WIDTH = 90;
    public static final int PADDLE_SPEED = 10;
    public static final int BALL_RADIUS = 5;
    public static final int BALL_SPEED = 5;
    private final SpriteCollection sprites;
    private final GameEnvironment environment;
    private final GUI gui;
    private final biuoop.KeyboardSensor keyboard;
    private final List<Sprite> removedSprites;
    private BlockRemover blockRemover;
    private BallRemover ballRemover;
    private Counter score;
    private ScoreTrackingListener scoreTracker;
    /**
     * Constructs a new Game instance.
     * Initializes the lists for sprites and collidables, creates a GUI window,
     * and obtains the keyboard sensor for user input.
     */
    public Game() {
        List<Sprite> spriteList = new ArrayList<>();
        this.sprites = new SpriteCollection(spriteList);
        this.removedSprites = new ArrayList<>();
        List<Collidable> collidableList = new ArrayList<>();
        this.environment = new GameEnvironment(collidableList);
        this.gui = new GUI("Arkanoid", SCREEN_WIDTH, SCREEN_HEIGHT);
        this.keyboard = gui.getKeyboardSensor();
    }
    /**
     * Gets the game environment.
     *
     * @return the game environment
     */
    public GameEnvironment getEnvironment() {
        return this.environment;
    }
    /**
     * Adds a collidable object to the game environment.
     *
     * @param c the collidable object to add
     */
    public void addCollidable(Collidable c) {
        this.environment.addCollidable(c);
    }
    /**
     * Adds a sprite object to the game.
     *
     * @param s the sprite object to add
     */
    public void addSprite(Sprite s) {
        this.sprites.addSprite(s);
    }
    /**
     * Initializes a new game session by creating and adding blocks, paddle, and balls to the game.
     */
    public void initialize() {
        this.score = new Counter();
        this.score.setValue(0);
        ScoreIndicator scoreIndicator = new ScoreIndicator(score);
        this.scoreTracker = new ScoreTrackingListener(score);
        this.sprites.addSprite(scoreIndicator);
        Counter blockCounter = new Counter();
        this.blockRemover = new BlockRemover(this, blockCounter);
        Counter ballCounter = new Counter();
        this.ballRemover = new BallRemover(this, ballCounter);
        createPaddle();
        createBalls();
        createBlocks();
    }
    private void createPaddle() {
        Point leftUpperPointOfPaddle = new Point(370, 560);
        Rectangle paddleRec = new Rectangle(leftUpperPointOfPaddle, PADDLE_WIDTH, BLOCK_HEIGHT);
        Paddle paddle = new Paddle(paddleRec, Color.CYAN, this.keyboard, PADDLE_SPEED);
        paddle.addToGame(this);
    }
    private void createBalls() {
        Point ballCenter = new Point(CENTER_POINT, CENTER_POINT);
        Ball ball1 = new Ball(ballCenter, BALL_RADIUS, Color.BLACK, this.environment);
        ball1.setVelocity(Velocity.fromAngleAndSpeed(14, BALL_SPEED));
        ball1.addHitListener(ballRemover);
        ball1.addToGame(this);
        this.ballRemover.getCounter().increase(1);
        Ball ball2 = new Ball(new Point(100, 250), BALL_RADIUS, Color.MAGENTA, this.environment);
        ball2.setVelocity(Velocity.fromAngleAndSpeed(22, BALL_SPEED));
        ball2.addHitListener(ballRemover);
        ball2.addToGame(this);
        this.ballRemover.getCounter().increase(1);
        Ball ball3 = new Ball(new Point(200, 350), BALL_RADIUS, Color.PINK, this.environment);
        ball3.setVelocity(Velocity.fromAngleAndSpeed(37, BALL_SPEED));
        ball3.addHitListener(ballRemover);
        ball3.addToGame(this);
        this.ballRemover.getCounter().increase(1);
    }
    private void createBlocks() {
        drawLineOfBlocks(12, 100, Color.green);
        drawLineOfBlocks(11, 120, Color.red);
        drawLineOfBlocks(10, 140, Color.blue);
        drawLineOfBlocks(9, 160, Color.pink);
        drawLineOfBlocks(8, 180, Color.yellow);
        drawLineOfBlocks(7, 200, Color.gray);
        Point pointOfLeftBound = new Point(SCREEN_START, BLOCK_HEIGHT);
        Block blockLeft = new Block(new Rectangle(pointOfLeftBound, BLOCK_HEIGHT,
                SCREEN_HEIGHT - BLOCK_HEIGHT), randomColor());
        blockLeft.addToGame(this);
        Point pointOfRightBound = new Point(SCREEN_WIDTH - BLOCK_HEIGHT, BLOCK_HEIGHT);
        Block blockRight = new Block(new Rectangle(pointOfRightBound, BLOCK_HEIGHT,
                SCREEN_HEIGHT - BLOCK_HEIGHT), randomColor());
        blockRight.addToGame(this);
        Point pointOfUpperBound = new Point(SCREEN_START, BLOCK_HEIGHT);
        Block blockUpper = new Block(new Rectangle(pointOfUpperBound, SCREEN_WIDTH, BLOCK_HEIGHT), randomColor());
        blockUpper.addToGame(this);
        Point pointOfLowerBound = new Point(SCREEN_START, SCREEN_HEIGHT - DEATH_BLOCK_HEIGHT);
        Block deathBlock = new Block(new Rectangle(pointOfLowerBound, SCREEN_WIDTH, DEATH_BLOCK_HEIGHT), randomColor());
        deathBlock.addToGame(this);
        deathBlock.addHitListener(ballRemover);
    }
    /**
     * Runs the game's main animation loop.
     * Manages the drawing of sprites, updating of their positions, and timing of frames.
     */
    public void run() {
        Sleeper sleeper = new Sleeper();
        showCountdown(sleeper);
        int framesPerSecond = 60;
        int millisecondsPerFrame = 1000 / framesPerSecond;
        while (true) {
            long startTime = System.currentTimeMillis(); // timing
            DrawSurface d = gui.getDrawSurface();
            this.sprites.drawAllOn(d);
            gui.show(d);
            this.sprites.notifyAllTimePassed();
            // timing
            long usedTime = System.currentTimeMillis() - startTime;
            long milliSecondLeftToSleep = millisecondsPerFrame - usedTime;
            if (milliSecondLeftToSleep > 0) {
                sleeper.sleepFor(milliSecondLeftToSleep);
            }
            if (!removedSprites.isEmpty()) {
                for (Sprite sprite : removedSprites) {
                    this.sprites.removeSprite(sprite);
                }
                removedSprites.clear();
            }
            if (this.ballRemover.getCounter().getValue() == 0) {
                gui.close();
                return;
            }
            if (this.blockRemover.getCounter().getValue() == 0) {
                this.score.increase(100);
                gui.close();
                return;
            }
        }
    }

    private void showCountdown(Sleeper sleeper) {
        for (int secondsLeft = 3; secondsLeft > 0; secondsLeft--) {
            DrawSurface surface = gui.getDrawSurface();
            this.sprites.drawAllOn(surface);

            int centerX = surface.getWidth() / 2;
            int centerY = surface.getHeight() / 2;
            surface.setColor(new Color(19, 25, 48));
            surface.fillCircle(centerX, centerY, 52);
            surface.setColor(Color.WHITE);
            surface.drawText(centerX - 18, centerY + 21, Integer.toString(secondsLeft), 64);
            gui.show(surface);
            sleeper.sleepFor(1000);
        }
    }

    /**
     * Generates a random color.
     *
     * @return a randomly generated Color object
     */
    public static Color randomColor() {
        Random random = new Random();
        int red = random.nextInt(256);
        int green = random.nextInt(256);
        int blue = random.nextInt(256);
        return new Color(red, green, blue);
    }
    /**
     * Draws a line of rectangles with specified parameters.
     *
     * @param numOfRec the number of rectangles in the line
     * @param height   the vertical position (y-coordinate) of the line
     * @param color    the color of the rectangles
     */
    public void drawLineOfBlocks(int numOfRec, int height, Color color) {
        for (int i = 1; i < numOfRec + 1; i++) {
            Point upperLeft = new Point((SCREEN_WIDTH - BLOCK_HEIGHT - BLOCK_WIDTH * i), height);
            Rectangle rectangle = new Rectangle(upperLeft, BLOCK_WIDTH, BLOCK_HEIGHT);
            Block block = new Block(rectangle, color);
            block.addToGame(this);
            block.addHitListener(this.blockRemover);
            block.addHitListener(this.scoreTracker);
            this.blockRemover.getCounter().increase(1);
        }
    }
    /**
     * Remove collidable.
     *
     * @param c the collidable
     */
    public void removeCollidable(Collidable c) {
        this.getEnvironment().getCollidableList().remove(c);
        this.blockRemover.getCounter().decrease(1);
    }
    /**
     * Remove sprite: the method add the sprites to a list hold the object to be removed in
     * the end of the iteration.
     *
     * @param sprite the s : sprite to be removed (block that got hit, ball hit the death zone screen).
     */
    public void removeSprite(Sprite sprite) {
        this.removedSprites.add(sprite);
    }
}
