package yogibeargame;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import javax.swing.AbstractAction;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import javax.swing.Timer;

/**
 *
 * @author X5TGH1
 */
public class GameEngine extends JPanel {

    private final int FPS = 60;
    private final int SPEED = 6;

    private final Color background;
    private final Yogi yogi;
    private final Level level;
    private final Timer newFrameTimer;
    private final Timer timer;

    private int moveX;
    private int moveY;
    private int lives;
    private int time;

    public GameEngine() {
        super();

        this.background = new Color(144, 238, 144);
        this.yogi = new Yogi();
        this.level = new Level();
        this.newFrameTimer = new Timer(1000 / FPS, new NewFrameListener());
        this.timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                time++;
            }
        });

        this.moveX = 0;
        this.moveY = 0;
        this.lives = 3;

        this.getInputMap().put(KeyStroke.getKeyStroke(KeyEvent.VK_W, 0, false), "w down");
        this.getActionMap().put("w down", new MoveY(-SPEED));
        this.getInputMap().put(KeyStroke.getKeyStroke(KeyEvent.VK_W, 0, true), "w up");
        this.getActionMap().put("w up", new MoveY(0));
        this.getInputMap().put(KeyStroke.getKeyStroke(KeyEvent.VK_S, 0, false), "s down");
        this.getActionMap().put("s down", new MoveY(SPEED));
        this.getInputMap().put(KeyStroke.getKeyStroke(KeyEvent.VK_S, 0, true), "s up");
        this.getActionMap().put("s up", new MoveY(0));
        this.getInputMap().put(KeyStroke.getKeyStroke(KeyEvent.VK_A, 0, false), "a down");
        this.getActionMap().put("a down", new MoveX(-SPEED));
        this.getInputMap().put(KeyStroke.getKeyStroke(KeyEvent.VK_A, 0, true), "a up");
        this.getActionMap().put("a up", new MoveX(0));
        this.getInputMap().put(KeyStroke.getKeyStroke(KeyEvent.VK_D, 0, false), "d down");
        this.getActionMap().put("d down", new MoveX(SPEED));
        this.getInputMap().put(KeyStroke.getKeyStroke(KeyEvent.VK_D, 0, true), "d up");
        this.getActionMap().put("d up", new MoveX(0));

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

        g.setColor(Color.WHITE);
        g.setFont(new Font("Monospaced", Font.BOLD, 20));
        g.drawString(String.join("    ", levelText, livesText, timeText), 14, 14 * 40 + 26);
    }

    class NewFrameListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            yogi.setX(yogi.getX() + moveX);
            yogi.setY(yogi.getY() + moveY);

            Wall colliding = level.collidingWall(yogi);
            if (colliding != null) {
                if (moveX != 0) {
                    yogi.setX(yogi.getX() - moveX);
                }
                if (moveY != 0) {
                    yogi.setY(yogi.getY() - moveY);
                }
            }

            level.updateBaskets(yogi);

            if (level.isCaught(yogi)) {
                if (--lives == 0) {
                    lives = 3;
                    level.restart();
                }
                yogi.setX(40);
                yogi.setY(40);
            }

            if (level.isFinished()) {
                level.nextLevel();
                yogi.setX(40);
                yogi.setY(40);
            }

            level.moveRangers();

            repaint();
        }
    }

    class MoveX extends AbstractAction {

        private int dx;

        public MoveX(int value) {
            this.dx = value;
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            moveX = dx;
        }
    }

    class MoveY extends AbstractAction {

        private int dy;

        public MoveY(int value) {
            this.dy = value;
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            moveY = dy;
        }
    }
}
