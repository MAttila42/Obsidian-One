package blackholegame;

import java.awt.Color;

/**
 * Abstract class to represent a cell on the board
 *
 * @author X5TGH1
 */
public abstract class Cell {

    protected final Color color;

    /**
     * Constructor for a cell
     *
     * @param color the color of the cell
     */
    public Cell(Color color) {
        this.color = color;
    }

    /**
     * Get the color of the cell
     *
     * @return the color of the cell
     */
    public Color getColor() {
        return this.color;
    }

    /**
     * Check if the cell is enabled in the given game model
     *
     * @param model the game model
     * @return true if the cell is enabled
     */
    public boolean isEnabled(BlackHoleGameModel model) {
        return model.isCellEnabled(this);
    }

    /**
     * Handle clicking on the cell in the given game model
     *
     * @param model the game model
     */
    public void click(BlackHoleGameModel model) {
    }

    /**
     * Get if the cell is capable of blocking movement
     *
     * @return true if the cell is blocking
     */
    public boolean isBlocking() {
        return false;
    }
}
