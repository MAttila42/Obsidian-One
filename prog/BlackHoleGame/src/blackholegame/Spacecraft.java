package blackholegame;

import java.awt.Color;

/**
 * Spacecraft cell class to indicate a spacecraft on the board
 *
 * @author X5TGH1
 */
public class Spacecraft extends Cell {

    private final int owner;

    /**
     * Constructor for a spacecraft cell
     *
     * @param color the color of the spacecraft
     * @param owner the owner of the spacecraft
     */
    public Spacecraft(Color color, int owner) {
        super(color);
        this.owner = owner;
    }

    /**
     * Get the owner of the spacecraft
     *
     * @return the owner of the spacecraft
     */
    public int getOwner() {
        return this.owner;
    }

    @Override
    public boolean isEnabled(BlackHoleGameModel model) {
        return model.isCellEnabled(this);
    }

    @Override
    public void click(BlackHoleGameModel model) {
        model.clickCell(this);
    }

    @Override
    public boolean isBlocking() {
        return true;
    }
}
