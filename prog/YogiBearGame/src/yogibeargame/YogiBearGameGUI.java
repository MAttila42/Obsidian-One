package yogibeargame;

import java.awt.Dimension;
import java.sql.SQLException;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;

/**
 *
 * @author X5TGH1
 */
class YogiBearGameGUI {

    private JFrame frame;
    private GameEngine gameArea;

    public YogiBearGameGUI() {
        frame = new JFrame("Yogi Bear Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        this.gameArea = new GameEngine();
        this.gameArea.setPreferredSize(new Dimension(800, 600));
        frame.getContentPane().add(gameArea);

        JMenuBar menuBar = new JMenuBar();
        frame.setJMenuBar(menuBar);

        JMenu gameMenu = new JMenu("Game");
        menuBar.add(gameMenu);

        JMenuItem restart = new JMenuItem("Restart");
        restart.addActionListener(e -> {
            this.gameArea.restart();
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
