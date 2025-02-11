package bead1;

/**
 * Interface to implement radiations
 *
 * @author x5tgh1
 */
public interface Radiation {

    /**
     * Make a plant react to the current radiation and get the impact it makes.
     *
     * @param plant The plant that reacts to the radiation
     * @return The value of impact on the radiation (negative if delta, positive
     * if alpha)
     * @see Plant
     */
    public int impact(Plant plant);
}
