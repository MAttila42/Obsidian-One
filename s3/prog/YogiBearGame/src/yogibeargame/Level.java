package yogibeargame;

import java.awt.Graphics2D;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.time.Duration;
import java.util.ArrayList;

/**
 * The level class. It manages the level logic.
 *
 * @author X5TGH1
 */
public class Level {

    private final int RANGER_SPEED = 160;

    private final ArrayList<Wall> walls;
    private final ArrayList<Ranger> rangers;
    private final ArrayList<Basket> baskets;

    private int level;

    /**
     * Default constructor for the level class. It initializes the level.
     */
    public Level() {
        this.walls = new ArrayList<>();
        this.rangers = new ArrayList<>();
        this.baskets = new ArrayList<>();
        this.level = 1;
        loadLevel();
    }

    /**
     * Get the current level number.
     *
     * @return the current level number
     */
    public int getLevel() {
        return this.level;
    }

    /**
     * Set the current level number and loads it.
     *
     * @param level the new level number
     */
    public void setLevel(int level) {
        this.level = level;
        loadLevel();
    }

    /**
     * Load the current level.
     */
    private void loadLevel() {
        this.walls.clear();
        this.rangers.clear();
        this.baskets.clear();

        for (int i = 0; i < 20; i++) {
            this.walls.add(new Wall(i, -1));
        }
        for (int i = 0; i < 20; i++) {
            this.walls.add(new Wall(i, 14));
        }
        for (int i = 0; i < 15; i++) {
            this.walls.add(new Wall(-1, i));
        }
        for (int i = 0; i < 15; i++) {
            this.walls.add(new Wall(20, i));
        }

        try {
            String fileName = "resources/levels/lvl" + this.level + ".txt";
            InputStream inputStream = getClass().getClassLoader().getResourceAsStream(fileName);
            BufferedReader br = new BufferedReader(new InputStreamReader(inputStream));
            for (int y = 0; y < 14; y++) {
                String line = br.readLine();
                for (int x = 0; x < 20; x++) {
                    switch (line.charAt(x)) {
                        case '#':
                            this.walls.add(new Wall(x, y));
                            break;
                        case '-':
                            this.rangers.add(new Ranger(x, y, 'x'));
                            break;
                        case '|':
                            this.rangers.add(new Ranger(x, y, 'y'));
                            break;
                        case 'o':
                            this.baskets.add(new Basket(x, y));
                            break;
                    }
                }
            }
        } catch (IOException e) {
        }
    }

    /**
     * Draw all sprites on the level.
     *
     * @param g the graphics object to use for drawing
     */
    public void draw(Graphics2D g) {
        for (Wall wall : this.walls) {
            wall.draw(g);
        }
        for (Ranger ranger : this.rangers) {
            ranger.draw(g);
        }
        for (Basket basket : this.baskets) {
            basket.draw(g);
        }
    }

    /**
     * Move all rangers present on the level.
     */
    public void moveRangers(Duration dt) {
        for (Ranger ranger : rangers) {
            moveRanger(ranger, dt);
        }
    }

    /**
     * Move a single ranger with collision detection.
     */
    private void moveRanger(Ranger ranger, Duration dt) {
        double speed = RANGER_SPEED * dt.toMillis() / 1000.0;
        if (ranger.getMoveAxis() == 'x') {
            ranger.setX(
                    ranger.getX()
                    + ranger.getMoveDirection()
                    * speed);
        } else {
            ranger.setY(
                    ranger.getY()
                    + ranger.getMoveDirection()
                    * speed);
        }

        Wall colliding = collidingWall(ranger);
        if (colliding != null) {
            ranger.flipDirection();
            moveRanger(ranger, dt);
        }
    }

    /**
     * Check if a sprite is colliding with any wall.
     *
     * @param sprite the sprite to check for collision
     * @return the wall the sprite is colliding with, or null if no collision
     */
    public Wall collidingWall(Sprite sprite) {
        for (Wall wall : this.walls) {
            if (wall.collidesWith(sprite)) {
                return wall;
            }
        }
        return null;
    }

    /**
     * Update the baskets on the level.
     *
     * @param yogi the yogi sprite to check for basket collisions
     */
    public void updateBaskets(Yogi yogi) {
        this.baskets.removeIf(b -> b.collidesWith(yogi));
    }

    /**
     * Check if the level is finished (aka. all baskets collected).
     *
     * @return true if the level is finished, false otherwise
     */
    public boolean isFinished() {
        return this.baskets.isEmpty();
    }

    /**
     * Check if the yogi sprite is caught by any ranger.
     *
     * @param yogi the yogi sprite to check for ranger collisions
     * @return true if Yogi is caught, false otherwise
     */
    public boolean isCaught(Yogi yogi) {
        for (Ranger ranger : this.rangers) {
            if (ranger.collidesWith(yogi)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Load the next level.
     */
    public void nextLevel() {
        this.level++;
        loadLevel();
    }
}
