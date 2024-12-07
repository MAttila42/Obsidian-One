package yogibeargame;

import java.awt.Color;
import java.awt.Graphics2D;

/**
 *
 * @author X5TGH1
 */
public class Wall extends Sprite {
    
    public Wall(int x, int y) {
        super(x, y, Color.BLACK);
    }
    
    @Override
    public void draw(Graphics2D g) {
        super.draw(g);
        
        g.fillRect(x, y, SIZE, SIZE);
    }
}
