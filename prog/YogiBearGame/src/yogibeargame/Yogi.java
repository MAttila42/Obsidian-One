package yogibeargame;

import java.awt.Color;
import java.awt.Graphics2D;

/**
 *
 * @author X5TGH1
 */
public class Yogi extends Sprite {

    public Yogi() {
        super(1, 1, new Color(123, 63, 0));
    }

    @Override
    public void draw(Graphics2D g) {
        super.draw(g);

        g.fillPolygon(
                new int[]{x + (this.SIZE) / 2, x, x + SIZE},
                new int[]{y, y + SIZE, y + SIZE},
                3);
    }
}
