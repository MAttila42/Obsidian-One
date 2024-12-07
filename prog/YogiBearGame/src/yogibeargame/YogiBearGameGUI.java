package yogibeargame;

import java.awt.Dimension;
import javax.swing.JFrame;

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
        
        frame.setResizable(false);
        frame.pack();
        frame.setVisible(true);
    }
}
