package yogibeargame;

import java.awt.Color;
import java.awt.Graphics2D;

/**
 *
 * @author X5TGH1
 */
public class Basket extends Sprite {
    
    public Basket(int x, int y) {
        super(x, y, new Color(230, 168, 23));
    }
    
    @Override
    public void draw(Graphics2D g) {
        super.draw(g);
        
        g.fillOval(x, y, SIZE, SIZE);
    }
}
