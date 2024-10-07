package bead1;

/**
 * A type of plant that favors Alpha radiation
 *
 * @author x5tgh1
 */
public class Puffancs extends Plant {

    /**
     * Constructor to create an instance of Puffancs with some initial values
     *
     * @param name A name for the instance
     * @param nutrient Initial nutrient value
     */
    public Puffancs(String name, int nutrient) {
        super(name, nutrient);
    }

    @Override
    public int react(AlphaRadiation radiation) {
        this.nutrient += 2;
        return 10;
    }

    @Override
    public int react(DeltaRadiation radiation) {
        this.nutrient -= 2;
        return 10;
    }

    @Override
    public int react(NoRadiation radiation) {
        this.nutrient -= 1;
        return 10;
    }

    @Override
    public boolean isAlive() {
        return 0 < this.nutrient && this.nutrient <= 10;
    }
}
