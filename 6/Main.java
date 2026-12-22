import java.awt.Color;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.util.ArrayList;
import javax.swing.JFrame;
import javax.swing.JPanel;

class Ball extends Thread {
    JPanel panel;
    int step;
    int size;
    int x;
    int y;

    Ball(JPanel panel, int step, int size, int x0, int y0) {
        this.panel = panel;
        this.step = step;
        this.size = size;
        this.x = x0;
        this.y = y0;
    }

    public void run() {
        int xdir = 1;
        int ydir = 1;

        while (true) {
            if (panel.getWidth() > 0 && panel.getHeight() > 0) {
                if (x > panel.getWidth() - size) xdir = -1;
                if (x < 0) xdir = 1;
                if (y > panel.getHeight() - size) ydir = -1;
                if (y < 0) ydir = 1;

                x += xdir * step;
                y += ydir * step;
                panel.repaint();
            }

            try {
                Thread.sleep(20);
            } catch (InterruptedException e) {
            }
        }
    }
}

class BallPanel extends JPanel {
    ArrayList<Ball> balls = new ArrayList<Ball>();

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.WHITE);
        for (int i = 0; i < balls.size(); i++) {
            Ball b = balls.get(i);
            g.fillOval(b.x, b.y, b.size, b.size);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Потоки");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 500);
        frame.setLocation(200, 200);
        frame.setLayout(new GridLayout());

        BallPanel panel = new BallPanel();
        panel.setBackground(Color.GRAY);

        Ball ball1 = new Ball(panel, 2, 50, 200, 40);
        Ball ball2 = new Ball(panel, 10, 20, 100, 50);
        Ball ball3 = new Ball(panel, 5, 30, 30, 30);

        panel.balls.add(ball1);
        panel.balls.add(ball2);
        panel.balls.add(ball3);

        frame.add(panel);
        frame.setVisible(true);

        ball1.start();
        ball2.start();
        ball3.start();
    }
}
