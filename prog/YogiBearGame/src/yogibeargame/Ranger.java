package yogibeargame;

import java.awt.Color;
import java.awt.Graphics2D;

/**
 *
 * @author X5TGH1
 */
public class Ranger extends Sprite {

    private final char moveAxis;
    private int moveDirection;

    public Ranger(int x, int y, char moveAxis) {
        super(x, y, Color.DARK_GRAY);

        this.moveAxis = moveAxis;
        this.moveDirection = 1;
    }

    public char getMoveAxis() {
        return this.moveAxis;
    }

    public int getMoveDirection() {
        return this.moveDirection;
    }

    public void flipDirection() {
        this.moveDirection *= -1;
    }

    @Override
    public void draw(Graphics2D g) {
        super.draw(g);

        g.fillRect(x, y, SIZE, SIZE);
        g.setColor(Color.RED);
        g.drawRect(x - SIZE, y - SIZE, SIZE * 3, SIZE * 3);
    }

    @Override
    public boolean collidesWith(Sprite sprite) {
        int dx = xDistanceFrom(sprite);
        int dy = yDistanceFrom(sprite);
        boolean isX = xDistanceFrom(sprite) < SIZE;
        boolean isY = yDistanceFrom(sprite) < SIZE;
        boolean isBoth = isX && isY;
        if (isBoth) {
           int what = 0;
        }
        return isBoth;
    }
}
