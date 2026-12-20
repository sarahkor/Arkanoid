import game.Game;

/**
 * This class represents the entry point for running the Ass3Game application.
 * It initializes and starts the game.
 */
public class Ass5Game {
    /**
     * Main method to start the Ass3Game application.
     *
     * @param args Command-line arguments (not used in this application).
     */
    public static void main(String[] args) {
        // Create a new instance of the Game class
        Game game = new Game();
        // Initialize the game environment, including setting up the game objects
        game.initialize();
        // Start the game loop to run the game
        game.run();
    }
}