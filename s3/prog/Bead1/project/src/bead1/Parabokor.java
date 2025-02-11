package bead1;

/**
 * A type of plant that favors both Alpha and Delta radiations
 *
 * @author x5tgh1
 */
public class Parabokor extends Plant {

    /**
     * Constructor to create an instance of Parabokor with some initial values
     *
     * @param name A name for the instance
     * @param nutrient Initial nutrient value
     */
    public Parabokor(String name, int nutrient) {
        super(name, nutrient);
    }

    @Override
    public int react(AlphaRadiation radiation) {
        this.nutrient += 1;
        return 0;
    }

    @Override
    public int react(DeltaRadiation radiation) {
        this.nutrient += 1;
        return 0;
    }

    @Override
    public int react(NoRadiation radiation) {
        this.nutrient -= 1;
        return 0;
    }
}
