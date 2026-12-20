package game;
/**
 * The type Counter: responsible for keeping track of the number of blocks in the game.
 */
public class Counter {
    private int numberOfBlocks;
    /**
     * constructor.
     */
    public Counter() {
        this.numberOfBlocks = 0;
    }
    /**
     * Increase.The Method is in charge to increase the counter that hold how many blocks in the game.
     *
     * @param number the number : the current amount of blocks.
     */
    public void increase(int number) {
        this.numberOfBlocks += number;
    }
    /**
     * Decrease. The Method is in charge to decrease the counter that hold how many blocks in the game.
     *
     * @param number the number : the current amount of blocks
     */
    public void decrease(int number) {
        this.numberOfBlocks -= number;
    }
    /**
     * Gets value.
     *
     * @return the value : number of blocks still in the game.
     */
    public int getValue() {
        return this.numberOfBlocks;
    }
    /**
     * Sets value. throw that method we set the number of blocks still in play.
     * we can change that number by using that method.
     *
     * @param number the number
     */
    public void setValue(int number) {
        this.numberOfBlocks = number;
    }
}