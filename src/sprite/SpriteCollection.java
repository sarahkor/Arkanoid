package sprite;
import java.util.List;
import biuoop.DrawSurface;
/**
 * The type SpriteCollection. represents a collection of sprites that manages and operates on a list of Sprite objects.
 */
public class SpriteCollection {
    private final List<Sprite> spriteList;
    /**
     * Constructs a SpriteCollection with the given list of sprites.
     *
     * @param sprites the initial list of sprites to populate the collection
     */
    public SpriteCollection(List<Sprite> sprites) {
        this.spriteList = sprites;
    }
    /**
     * Returns the list of sprites in this collection.
     *
     * @return the list of sprites
     */
    public List<Sprite> getSpriteList() {
        return this.spriteList;
    }
    /**
     * Adds a sprite to the collection.
     *
     * @param s the sprite to add
     */
    public void addSprite(Sprite s) {
        spriteList.add(s);
    }
    /**
     * Notifies all sprites in the collection that time has passed.
     * This method calls the timePassed() method on each sprite.
     */
    public void notifyAllTimePassed() {
        for (Sprite sprite : this.spriteList) {
            sprite.timePassed();
        }
    }
    /**
     * Draws all sprites in the collection onto the specified DrawSurface.
     * This method calls the drawOn(d) method on each sprite.
     *
     * @param d the DrawSurface onto which sprites will be drawn
     */
    public void drawAllOn(DrawSurface d) {
        for (Sprite sprite : this.spriteList) {
            sprite.drawOn(d);
        }
    }
    /**
     * Remove sprite : the method remove sprite from the game.
     *
     * @param remove the remove : object (sprites) to be removed.
     */
    public void removeSprite(Sprite remove) {
        spriteList.remove(remove);
    }
}