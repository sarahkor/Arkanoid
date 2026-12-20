package game;
/**
 * The interface Hit notifier.The classes that implement that interface need to
 * add or remove listener.
 */
public interface HitNotifier {
    /**
     * Add hit listener. add a listener to hit events.
     *
     * @param hl the hl
     */
    void addHitListener(HitListener hl);
    /**
     * Remove hit listener.
     *
     * @param hl the hl : Remove a listener from the list of listeners to hit events.
     */
    void removeHitListener(HitListener hl);
}