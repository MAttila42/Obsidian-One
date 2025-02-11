package yogibeargame;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.sql.SQLException;
import javax.swing.AbstractAction;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import javax.swing.Timer;
import java.time.Duration;
import java.time.LocalTime;

/**
 * The game engine class. It manages the game logic and the game window.
 *
 * @author X5TGH1
 */
public class GameEngine extends JPanel {

    private final int MAX_FPS = 120;
    private final int SPEED = 240;

    private final Color background;
    private final Yogi yogi;
    private final Level level;
    private final Timer newFrameTimer;
    private final Timer timer;

    private boolean moveUp;
    private boolean moveDown;
    private boolean moveLeft;
    private boolean moveRight;
    private int lives;
    private int time;
    private int frameCount;
    private int fps;
    private LocalTime lastFrame;

    /**
     * Default constructor for the game engine class. It initializes the game
     * window and the game logic.
     */
    public GameEngine() {
        super();

        this.background = new Color(240, 248, 255);
        this.yogi = new Yogi();
        this.level = new Level();
        this.newFrameTimer = new Timer(1000 / MAX_FPS, new NewFrameListener());
        this.timer = new Timer(1000, e -> {
            time++;
            this.fps = this.frameCount;
            this.frameCount = 0;
        });

        this.moveUp = false;
        this.moveDown = false;
        this.moveRight = false;
        this.moveLeft = false;
        this.lives = 3;
        this.lastFrame = LocalTime.now();

        this.getInputMap().put(KeyStroke.getKeyStroke(KeyEvent.VK_W, 0, false), "w down");
        this.getActionMap().put("w down", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                moveUp = true;
            }
        });
        this.getInputMap().put(KeyStroke.getKeyStroke(KeyEvent.VK_W, 0, true), "w up");
        this.getActionMap().put("w up", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                moveUp = false;
            }
        });
        this.getInputMap().put(KeyStroke.getKeyStroke(KeyEvent.VK_S, 0, false), "s down");
        this.getActionMap().put("s down", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                moveDown = true;
            }
        });
        this.getInputMap().put(KeyStroke.getKeyStroke(KeyEvent.VK_S, 0, true), "s up");
        this.getActionMap().put("s up", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                moveDown = false;
            }
        });
        this.getInputMap().put(KeyStroke.getKeyStroke(KeyEvent.VK_A, 0, false), "a down");
        this.getActionMap().put("a down", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                moveLeft = true;
            }
        });
        this.getInputMap().put(KeyStroke.getKeyStroke(KeyEvent.VK_A, 0, true), "a up");
        this.getActionMap().put("a up", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                moveLeft = false;
            }
        });
        this.getInputMap().put(KeyStroke.getKeyStroke(KeyEvent.VK_D, 0, false), "d down");
        this.getActionMap().put("d down", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                moveRight = true;
            }
        });
        this.getInputMap().put(KeyStroke.getKeyStroke(KeyEvent.VK_D, 0, true), "d up");
        this.getActionMap().put("d up", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                moveRight = false;
            }
        });

        this.newFrameTimer.start();
        this.timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;

        setBackground(this.background);
        this.yogi.draw(g2);
        this.level.draw(g2);

        String levelText = "Level: " + (this.level.getLevel());
        String livesText = "Lives: " + this.lives;
        int minutes = this.time / 60;
        int seconds = this.time % 60;
        String timeText = String.format("Time: %02d:%02d", minutes, seconds);
        String fpsText = "FPS: " + this.fps;

        g.setColor(Color.WHITE);
        g.setFont(new Font("Monospaced", Font.BOLD, 20));
        g.drawString(String.join("    ", levelText, livesText, timeText, fpsText), 14, 14 * 40 + 26);
    }

    /**
     * Restarts the game, setting everything to its initial state.
     */
    public void restart() {
        yogi.setX(40);
        yogi.setY(40);
        this.lives = 3;
        this.time = 0;
        this.timer.restart();
        this.newFrameTimer.restart();
        this.level.setLevel(1);
        this.lastFrame = LocalTime.now();
    }

    /**
     * Listener class for the new frame timer. It updates the game state and
     * repaints the game window.
     */
    class NewFrameListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            Duration dt = Duration.between(lastFrame, LocalTime.now());
            double speed = SPEED * (dt.toMillis() / 1000.0);

            if (moveRight) {
                yogi.setX(yogi.getX() + speed);
            }
            if (moveLeft) {
                yogi.setX(yogi.getX() - speed);
            }
            Wall colliding = level.collidingWall(yogi);
            if (colliding != null) {
                if (moveRight) {
                    yogi.setX(yogi.getX() + yogi.xDistanceFrom(colliding));
                }
                if (moveLeft) {
                    yogi.setX(yogi.getX() - yogi.xDistanceFrom(colliding));
                }
            }

            if (moveUp) {
                yogi.setY(yogi.getY() - speed);
            }
            if (moveDown) {
                yogi.setY(yogi.getY() + speed);
            }
            colliding = level.collidingWall(yogi);
            if (colliding != null) {
                if (moveUp) {
                    yogi.setY(yogi.getY() - yogi.yDistanceFrom(colliding));
                }
                if (moveDown) {
                    yogi.setY(yogi.getY() + yogi.yDistanceFrom(colliding));
                }
            }

            level.updateBaskets(yogi);

            if (level.isCaught(yogi)) {
                if (--lives == 0) {
                    newFrameTimer.stop();
                    try {
                        new Leaderboard().save(level.getLevel(), time);
                    } catch (SQLException ex) {
                        System.out.println(ex.getMessage());
                    }
                } else {
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException ex) {
                        System.out.println(ex.getMessage());
                    }
                }
                yogi.setX(40);
                yogi.setY(40);
            }

            if (level.isFinished()) {
                if (level.getLevel() == 10) {
                    newFrameTimer.stop();
                    try {
                        new Leaderboard().save(level.getLevel() + 1, time);
                    } catch (SQLException ex) {
                        System.out.println(ex.getMessage());
                    }
                }
                level.nextLevel();
                yogi.setX(40);
                yogi.setY(40);
            }

            level.moveRangers(dt);

            lastFrame = LocalTime.now();
            frameCount++;

            repaint();
        }
    }
}
