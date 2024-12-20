package yogibeargame;

import java.awt.Dimension;
import java.sql.SQLException;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;

/**
 * The GUI class. It manages the game window and the menu bar.
 *
 * @author X5TGH1
 */
class YogiBearGameGUI {

    /**
     * Default constructor for the GUI class. It initializes the game window and the menu bar.
     */
    public YogiBearGameGUI() {
        JFrame frame = new JFrame("Rage Game - Global");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        GameEngine gameArea = new GameEngine();
        gameArea.setPreferredSize(new Dimension(800, 600));
        frame.getContentPane().add(gameArea);

        JMenuBar menuBar = new JMenuBar();
        frame.setJMenuBar(menuBar);

        JMenu gameMenu = new JMenu("Game");
        menuBar.add(gameMenu);

        JMenuItem restart = new JMenuItem("Restart");
        restart.addActionListener(e -> {
            gameArea.restart();
        });
        gameMenu.add(restart);

        JMenuItem leaderboard = new JMenuItem("Leaderboard");
        leaderboard.addActionListener(e -> {
            try {
                new Leaderboard().show();
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
                JOptionPane.showMessageDialog(null, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        gameMenu.add(leaderboard);

        frame.setResizable(false);
        frame.pack();
        frame.setVisible(true);
    }
}
