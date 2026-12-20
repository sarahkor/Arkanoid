package game;
import collidable.Collidable;
import collidable.CollisionInfo;
import geometry.Point;
import geometry.Line;
import java.util.List;
/**
 * The GameEnvironment class manages a collection of collidable objects and provides collision detection functionality.
 * Objects can be added to the environment, and collisions can be detected along a specified trajectory.
 */
public class GameEnvironment {
    private final List<Collidable> collidableList;
    /**
     * Constructs a GameEnvironment with a given list of collidables.
     *
     * @param c the initial list of collidables to populate the environment
     */
    public GameEnvironment(List<Collidable> c) {
        this.collidableList = c;
    }
    /**
     * Returns the list of collidable objects in this game environment.
     *
     * @return the list of collidables
     */
    public List<Collidable> getCollidableList() {
        return this.collidableList;
    }
    /**
     * Adds a collidable object to the game environment.
     *
     * @param c the collidable object to add
     */
    public void addCollidable(Collidable c) {
        this.collidableList.add(c);
    }
    /**
     * Determines the closest collision along the trajectory of a line segment.
     * Assumes an object moving from line.start() to line.end().
     *
     * @param trajectory the line representing the path of the object
     * @return the CollisionInfo object containing information about the closest collision,
     *         or null if no collision will occur
     */
    public CollisionInfo getClosestCollision(Line trajectory) {
        CollisionInfo info = null;
        for (Collidable collidable: collidableList) {
            Point intersectionPoint = trajectory.closestIntersectionToStartOfLine(collidable.getCollisionRectangle());
            // If there is an intersection, and it is closer than the current closest collision
            if (intersectionPoint != null && (info == null || intersectionPoint.distance(trajectory.start())
                    < info.collisionPoint().distance(trajectory.start()))) {
                // Update the closestCollision with the new collision information
                info = new CollisionInfo(intersectionPoint, collidable);
            }
        }
        return info;
    }
}