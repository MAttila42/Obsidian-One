package bead1;

/**
 * A type of plant that favors Delta radiation
 *
 * @author x5tgh1
 */
public class Deltafa extends Plant {

    /**
     * Constructor to create an instance of Deltafa with some initial values
     *
     * @param name A name for the instance
     * @param nutrient Initial nutrient value
     */
    public Deltafa(String name, int nutrient) {
        super(name, nutrient);
    }

    @Override
    public int react(AlphaRadiation radiation) {
        this.nutrient -= 3;
        return influence();
    }

    @Override
    public int react(DeltaRadiation radiation) {
        this.nutrient += 4;
        return influence();
    }

    @Override
    public int react(NoRadiation radiation) {
        this.nutrient -= 1;
        return influence();
    }

    private int influence() {
        if (this.nutrient < 5) {
            return -4;
        }
        if (this.nutrient > 10) {
            return 0;
        }
        return -1;
    }
}
