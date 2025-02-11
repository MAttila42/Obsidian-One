package blackholegame;

import java.awt.Color;

/**
 * Destination cell class to indicate valid moving locations
 *
 * @author X5TGH1
 */
public class Destination extends Cell {

    private final int x;
    private final int y;

    /**
     * Constructor for a destination cell
     *
     * @param x the x coordinate of the destination
     * @param y the y coordinate of the destination
     */
    public Destination(int x, int y) {
        super(new Color(155, 255, 155));
        this.x = x;
        this.y = y;
    }

    /**
     * Get the x coordinate of the destination
     * 
     * @return the x coordinate of the destination
     */
    public int getX() {
        return this.x;
    }

    /**
     * Get the y coordinate of the destination
     * 
     * @return the y coordinate of the destination
     */
    public int getY() {
        return this.y;
    }

    @Override
    public boolean isEnabled(BlackHoleGameModel model) {
        return model.isCellEnabled(this);
    }

    @Override
    public void click(BlackHoleGameModel model) {
        model.clickCell(this);
    }
}
