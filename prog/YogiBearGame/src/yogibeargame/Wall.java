package yogibeargame;

import java.awt.Color;
import java.awt.Graphics2D;

/**
 * The wall class. It represents the wall sprite in the game.
 *
 * @author X5TGH1
 */
public class Wall extends Sprite {
    
    /**
     * Constructor for the wall class. It initializes the wall with the given position.
     * 
     * @param x the x position of the wall
     * @param y the y position of the wall
     */
    public Wall(int x, int y) {
        super(x, y, Color.BLACK);
    }
    
    @Override
    public void draw(Graphics2D g) {
        super.draw(g);
        
        g.fillRect(x, y, SIZE, SIZE);
    }
}
