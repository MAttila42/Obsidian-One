package blackholegame;

import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.Timer;

/**
 * GUI class to manage input and output of the game
 *
 * @author X5TGH1
 */
public class BlackHoleGameGUI {

    private final JFrame frame;
    private JPanel gamePanel;
    private BlackHoleGameModel model;

    /**
     * Constructor for the GUI
     */
    public BlackHoleGameGUI() {
        this.frame = new JFrame("Black Hole Game");
        this.frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.frame.setPreferredSize(new Dimension(300, 300));

        JMenuBar menuBar = new JMenuBar();
        frame.setJMenuBar(menuBar);
        JMenu startGameMenu = new JMenu("Start Game");
        menuBar.add(startGameMenu);
        for (int i = 5; i <= 9; i += 2) {
            JMenuItem item = new JMenuItem(i + "x" + i);
            item.addActionListener(new StartActionListener(i));
            startGameMenu.add(item);
        }

        gamePanel = new JPanel();
        this.frame.add(gamePanel);

        this.frame.setResizable(false);
        this.frame.pack();
        this.frame.setVisible(true);
    }

    private void startGame(int size) {
        this.model = new BlackHoleGameModel(size);
        renderBoard();
    }

    private void renderBoard() {
        int frameSize = 40 * this.model.getSize();
        this.frame.remove(this.gamePanel);
        GridLayout layout = new GridLayout(
                this.model.getSize(),
                this.model.getSize());
        this.gamePanel = new JPanel(layout);

        for (int i = 0; i < this.model.getSize(); i++) {
            for (int j = 0; j < this.model.getSize(); j++) {
                Cell cell = this.model.getCell(i, j);
                this.gamePanel.add(getButtonFromCell(cell));
            }
        }

        this.frame.add(this.gamePanel);
        this.frame.setPreferredSize(new Dimension(frameSize, frameSize + 50));
        this.frame.pack();
        this.frame.revalidate();
        this.frame.repaint();
    }

    private JButton getButtonFromCell(Cell cell) {
        JButton button = new JButton();
        button.setPreferredSize(new Dimension(40, 40));
        button.setBackground(cell.getColor());
        button.setEnabled(cell.isEnabled(this.model));
        button.addActionListener(new ClickActionListener(cell));
        return button;
    }

    private void gameOver(int winner) {
        this.frame.remove(this.gamePanel);
        this.gamePanel = new JPanel();
        this.gamePanel.setLayout(new GridBagLayout());

        String winnerColor = winner == 0 ? "Red" : "Blue";
        JLabel label = new JLabel(
                winnerColor + " Won!",
                SwingConstants.CENTER);
        label.setFont(new Font("SansSerif", Font.BOLD, 24));

        this.gamePanel.add(label);
        this.frame.add(this.gamePanel);
        this.frame.pack();
        this.frame.revalidate();
        this.frame.repaint();

        Timer timer = new javax.swing.Timer(3000, e -> {
            startGame(this.model.getSize());
        });
        timer.setRepeats(false);
        timer.start();
    }

    class StartActionListener implements ActionListener {

        private final int size;

        public StartActionListener(int size) {
            super();
            this.size = size;
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            startGame(size);
        }
    }

    class ClickActionListener implements ActionListener {

        private final Cell cell;

        public ClickActionListener(Cell cell) {
            this.cell = cell;
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            cell.click(model);
            renderBoard();
            int winner = model.getWinner();
            if (winner != -1) {
                gameOver(winner);
            }
        }
    }
}
