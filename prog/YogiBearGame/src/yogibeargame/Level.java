package yogibeargame;

import java.awt.Graphics2D;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;

/**
 *
 * @author X5TGH1
 */
public class Level {

    private final int RANGER_SPEED = 4;

    private final ArrayList<Wall> walls;
    private final ArrayList<Ranger> rangers;
    private final ArrayList<Basket> baskets;

    private int level;

    public Level() {
        this.walls = new ArrayList<>();
        this.rangers = new ArrayList<>();
        this.baskets = new ArrayList<>();
        this.level = 1;
        loadLevel();
    }

    public int getLevel() {
        return this.level;
    }

    public void setLevel(int level) {
        this.level = level;
        loadLevel();
    }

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

    public void moveRangers() {
        for (Ranger ranger : rangers) {
            moveRanger(ranger);
        }
    }

    private void moveRanger(Ranger ranger) {
        if (ranger.getMoveAxis() == 'x') {
            ranger.setX(
                    ranger.getX()
                    + ranger.getMoveDirection()
                    * RANGER_SPEED);
        } else {
            ranger.setY(
                    ranger.getY()
                    + ranger.getMoveDirection()
                    * RANGER_SPEED);
        }

        Wall colliding = collidingWall(ranger);
        if (colliding != null) {
            ranger.flipDirection();
            moveRanger(ranger);
        }
    }

    public Wall collidingWall(Sprite sprite) {
        for (Wall wall : this.walls) {
            if (wall.collidesWith(sprite)) {
                return wall;
            }
        }
        return null;
    }

    public void updateBaskets(Yogi yogi) {
        this.baskets.removeIf(b -> b.collidesWith(yogi));
    }

    public boolean isFinished() {
        return this.baskets.isEmpty();
    }

    public boolean isCaught(Yogi yogi) {
        for (Ranger ranger : this.rangers) {
            if (ranger.collidesWith(yogi)) {
                return true;
            }
        }
        return false;
    }

    public void nextLevel() {
        this.level++;
        loadLevel();
    }
}
