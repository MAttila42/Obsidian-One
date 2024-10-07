package bead1;

/**
 * Alpha implementation of the Radiation interface
 *
 * @author x5tgh1
 */
public class AlphaRadiation implements Radiation {

    @Override
    public int impact(Plant plant) {
        return plant.react(this);
    }

    @Override
    public String toString() {
        return "Alpha";
    }
}
