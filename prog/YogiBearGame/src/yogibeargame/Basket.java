package yogibeargame;

import java.awt.Color;
import java.awt.Graphics2D;

/**
 * The basket class. It represents the basket sprite in the game.
 *
 * @author X5TGH1
 */
public class Basket extends Sprite {
    
    /**
     * Constructor for the basket class. It initializes the basket with the given position.
     * 
     * @param x the x position of the basket
     * @param y the y position of the basket
     */
    public Basket(int x, int y) {
        super(x, y, new Color(232, 172, 65));
    }
    
    @Override
    public void draw(Graphics2D g) {
        super.draw(g);
        
        g.fillOval((int) x, (int) y, SIZE, SIZE);
    }
}
