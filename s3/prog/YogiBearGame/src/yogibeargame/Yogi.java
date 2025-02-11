package yogibeargame;

import java.awt.Color;
import java.awt.Graphics2D;

/**
 * The yogi class. It represents the yogi sprite in the game.
 *
 * @author X5TGH1
 */
public class Yogi extends Sprite {

    /**
     * Default constructor for the yogi class. It initializes the yogi at the
     * default location.
     */
    public Yogi() {
        super(1, 1, new Color(73, 151, 208));
    }

    @Override
    public void draw(Graphics2D g) {
        super.draw(g);

//        g.fillPolygon(
//                new int[]{(int) x + (this.SIZE) / 2, (int) x, (int) x + SIZE},
//                new int[]{(int) y, (int) y + SIZE, (int) y + SIZE},
//                3);
        g.fillRect((int) x, (int) y, SIZE, SIZE);
    }
}
