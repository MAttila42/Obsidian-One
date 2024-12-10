    package yogibeargame;

import java.awt.Color;
import java.awt.Graphics2D;

/**
 * The ranger class. It represents the ranger sprite in the game.
 *
 * @author X5TGH1
 */
public class Ranger extends Sprite {

    private final char moveAxis;
    private int moveDirection;

    /**
     * Constructor for the ranger class. It initializes the ranger with the given position and movement axis.
     * 
     * @param x the x position of the ranger
     * @param y the y position of the ranger
     * @param moveAxis the movement axis of the ranger
     */
    public Ranger(int x, int y, char moveAxis) {
        super(x, y, Color.DARK_GRAY);

        this.moveAxis = moveAxis;
        this.moveDirection = 1;
    }

    /**
     * Get the movement axis of the ranger.
     * 
     * @return the movement axis of the ranger
     */
    public char getMoveAxis() {
        return this.moveAxis;
    }

    /**
     * Get the movement direction of the ranger.
     * 
     * @return the movement direction of the ranger
     */
    public int getMoveDirection() {
        return this.moveDirection;
    }

    /**
     * Flip the movement direction of the ranger.
     */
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
