package bead1;

/**
 * Abstract class for plants
 *
 * @author x5tgh1
 */
public abstract class Plant {

    private final String name;
    protected int nutrient;

    /**
     * Gets the name of the plant
     *
     * @return the name of the plant
     */
    public String getName() {
        return this.name;
    }

    /**
     * Default constructor to create a type of plant with some initial values
     *
     * @param name A name for the instance
     * @param nutrient Initial nutrient value
     */
    public Plant(String name, int nutrient) {
        this.name = name;
        this.nutrient = nutrient;
    }

    /**
     * Makes the plant react to AlphaRadiation
     *
     * @param radiation An AlphaRadiation instance
     * @return The value of impact on the radiation (negative if delta, positive
     * if alpha)
     * @see AlphaRadiation
     */
    public abstract int react(AlphaRadiation radiation);

    /**
     * Makes the plant react to DeltaRadiation
     *
     * @param radiation A DeltaRadiation instance
     * @return The value of impact on the radiation (negative if delta, positive
     * if alpha)
     * @see DeltaRadiation
     */
    public abstract int react(DeltaRadiation radiation);

    /**
     * Makes the plant react to NoRadiation
     *
     * @param radiation A NoRadiation instance
     * @return The value of impact on the radiation (negative if delta, positive
     * if alpha)
     * @see NoRadiation
     */
    public abstract int react(NoRadiation radiation);

    /**
     * Gets whether the plant is alive or dead
     *
     * @return True if alive, False if dead
     */
    public boolean isAlive() {
        return this.nutrient > 0;
    }

    @Override
    public String toString() {
        return this.name + " - " + (isAlive() ? "alive " + this.nutrient : "dead");
    }
}
