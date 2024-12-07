package yogibeargame;

import java.awt.Color;
import java.awt.Graphics2D;

/**
 *
 * @author X5TGH1
 */
public class Sprite {

    protected final int SIZE = 40;

    private final Color color;

    protected int x;
    protected int y;

    public Sprite(int x, int y, Color color) {
        this.color = color;

        this.x = x * SIZE;
        this.y = y * SIZE;
    }

    public int getX() {
        return this.x;
    }
    
    public void setX(int value) {
        this.x = value;
    }

    public int getY() {
        return this.y;
    }
    
    public void setY(int value) {
        this.y = value;
    }

    public void draw(Graphics2D g) {
        g.setColor(color);
    }

    public boolean collidesWith(Sprite sprite) {
        return xDistanceFrom(sprite) < 0 && yDistanceFrom(sprite) < 0;
    }

    protected int xDistanceFrom(Sprite sprite) {
        if (this.x < sprite.x) {
            return sprite.x - (this.x + SIZE);
        } else {
            return this.x - (sprite.x + SIZE);
        }
    }

    protected int yDistanceFrom(Sprite sprite) {
        if (this.y < sprite.y) {
            return sprite.y - (this.y + SIZE);
        } else {
            return this.y - (sprite.y + SIZE);
        }
    }
}
