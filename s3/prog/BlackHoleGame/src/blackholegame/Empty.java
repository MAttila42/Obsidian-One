package blackholegame;

import java.awt.Color;

/**
 * Empty cell class to indicate an empty cell on the board
 *
 * @author X5TGH1
 */
public class Empty extends Cell {

    /**
     * Constructor for an empty cell
     */
    public Empty() {
        super(new Color(255, 255, 255));
    }
}
