package yogibeargame;

import java.awt.Color;
import java.awt.Graphics2D;

/**
 * Abstract sprite class that represents a game object.
 *
 * @author X5TGH1
 */
public abstract class Sprite {

    protected final int SIZE = 40;

    private final Color color;

    protected double x;
    protected double y;

    /**
     * Constructor for the sprite class. It initializes the sprite with the
     * given position and color.
     *
     * @param x the x position of the sprite
     * @param y the y position of the sprite
     * @param color the color of the sprite
     */
    public Sprite(int x, int y, Color color) {
        this.color = color;

        this.x = x * SIZE;
        this.y = y * SIZE;
    }

    /**
     * Get the x position of the sprite.
     *
     * @return the x position of the sprite
     */
    public double getX() {
        return this.x;
    }

    /**
     * Set the x position of the sprite.
     *
     * @param value the new x position of the sprite
     */
    public void setX(double value) {
        this.x = value;
    }

    /**
     * Get the y position of the sprite.
     *
     * @return the y position of the sprite
     */
    public double getY() {
        return (double) this.y;
    }

    /**
     * Set the y position of the sprite.
     *
     * @param value the new y position of the sprite
     */
    public void setY(double value) {
        this.y = value;
    }

    /**
     * Draw the sprite on the screen.
     *
     * @param g the graphics object to use for drawing
     */
    public void draw(Graphics2D g) {
        g.setColor(color);
    }

    /**
     * Check if the sprite is colliding with another sprite.
     *
     * @param sprite the sprite to check for collision
     * @return true if the sprites are colliding, false otherwise
     */
    public boolean collidesWith(Sprite sprite) {
        return xDistanceFrom(sprite) < 0 && yDistanceFrom(sprite) < 0;
    }

    /**
     * Get the distance between the sprite and another sprite on the x axis.
     *
     * @param sprite the sprite to calculate the distance to
     * @return the distance between the sprites on the x axis
     */
    protected double xDistanceFrom(Sprite sprite) {
        if (this.x < sprite.x) {
            return (sprite.x - (this.x + SIZE));
        } else {
            return (this.x - (sprite.x + SIZE));
        }
    }

    /**
     * Get the distance between the sprite and another sprite on the y axis.
     *
     * @param sprite the sprite to calculate the distance to
     * @return the distance between the sprites on the y axis
     */
    protected double yDistanceFrom(Sprite sprite) {
        if (this.y < sprite.y) {
            return (sprite.y - (this.y + SIZE));
        } else {
            return (this.y - (sprite.y + SIZE));
        }
    }
}
