import javax.swing.*;
import java.awt.*;
import java.util.concurrent.*;

public class FractalTree extends Canvas {
    /* Variables with class-wide visibility */
    private static boolean slowMode;

    private final ExecutorService executor = Executors.newFixedThreadPool(64);
    private final BlockingQueue<Line> lineQueue = new LinkedBlockingQueue<>(128);
    private final Counter counter = new Counter();

    /* Recursive function for calculating all drawcalls for the fractal tree */
    public void makeFractalTree(int x, int y, int angle, int height) {
        if (slowMode) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException ie) {
                ie.printStackTrace();
            }
        }

        if (height == 0) return;

        int x2 = x + (int)(Math.cos(Math.toRadians(angle)) * height * 8);
        int y2 = y + (int)(Math.sin(Math.toRadians(angle)) * height * 8);
        Color color = (height < 5) ? Color.GREEN : Color.BLACK;

        try {
            this.lineQueue.put(new Line(x, y, x2, y2, color));
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        this.counter.increment();
        this.executor.submit(() -> {
            try {
                makeFractalTree(x2, y2, angle - 20, height - 1);
            } finally {
                counter.decrement();
            }
        });
        makeFractalTree(x2, y2, angle+20, height-1);
    }

    /* Code for EDT */
    /* Must only contain swing code (draw things on the screen) */
    /* Must not contain calculations (do not use math and compute libraries here) */
    /* No need to understand swing, a simple endless loop that draws lines is enough */
    @Override
    public void paint(Graphics g) {
        while(true) {
            try {
                Line line = this.lineQueue.take();
                g.setColor(line.color);
                g.drawLine(line.x1, line.y1, line.x2, line.y2);
            } catch (InterruptedException e) {
                e.printStackTrace();
                break;
            }
        }
    }

    /* Code for main thread */
    public static void main(String[] args) {
        /* Parse args */
        slowMode = args.length != 0 && Boolean.parseBoolean(args[0]);

        /* Initialize graphical elements and EDT */
        FractalTree tree = new FractalTree();
        JFrame frame = new JFrame();
        frame.setSize(800,600);
        frame.setVisible(true);
        frame.add(tree);

        tree.counter.increment();
        tree.executor.submit(() -> {
            try {
                tree.makeFractalTree(390, 480, -90, 10);
            } finally {
                tree.counter.decrement();
            }
        });

        try {
            tree.counter.waitUntilDone();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        tree.executor.shutdown();

        /* Log success as last step */
        System.out.println("Main has finished");
    }
}
