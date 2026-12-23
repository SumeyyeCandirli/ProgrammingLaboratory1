package week13;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.Timer;

public class Week13 extends JPanel {

    private int ballX;
    private int ballY;

    private int targetX;
    private int targetY;
    private boolean hasTarget = false;

    private int radius = 20;
    private int targetRadius = 5;
    private int step = 4;
    private boolean firstDraw = true;

    private ArrayList<Point> trail = new ArrayList<>();
    private Timer timer;

    public Week13() {
        setBackground(Color.WHITE);

        // Save target on click, start a fresh dashed path, and start timer
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                targetX = e.getX();
                targetY = e.getY();
                hasTarget = true;

                trail.clear();
                trail.add(new Point(ballX, ballY));

                timer.start();
            }
        });

        timer = new Timer(15, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Move along the X axis
                int diffX = targetX - ballX;
                if (diffX > 0) {
                    if (diffX < step) {
                        ballX = targetX;
                    } else {
                        ballX = ballX + step;
                    }
                } else if (diffX < 0) {
                    if (-diffX < step) {
                        ballX = targetX;
                    } else {
                        ballX = ballX - step;
                    }
                }

                // Move along the Y axis
                int diffY = targetY - ballY;
                if (diffY > 0) {
                    if (diffY < step) {
                        ballY = targetY;
                    } else {
                        ballY = ballY + step;
                    }
                } else if (diffY < 0) {
                    if (-diffY < step) {
                        ballY = targetY;
                    } else {
                        ballY = ballY - step;
                    }
                }

                // Record current position for short dashed segments
                trail.add(new Point(ballX, ballY));

                // Stop and clear dashed path and red target once arrived
                if (ballX == targetX && ballY == targetY) {
                    timer.stop();
                    trail.clear();
                    hasTarget = false;
                }

                repaint();
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Place the ball at the center on the first paint
        if (firstDraw) {
            ballX = getWidth() / 2;
            ballY = getHeight() / 2;
            targetX = ballX;
            targetY = ballY;
            firstDraw = false;
        }

        Graphics2D g2 = (Graphics2D) g;

        // Draw short dashed segments while moving
        if (trail.size() > 1) {
            float[] dash = {8f, 6f};
            BasicStroke dashedStroke = new BasicStroke(
                2f,
                BasicStroke.CAP_ROUND,
                BasicStroke.JOIN_ROUND,
                1f,
                dash,
                0f
            );
            g2.setStroke(dashedStroke);
            g2.setColor(Color.GRAY);

            for (int i = 0; i < trail.size() - 1; i++) {
                Point p1 = trail.get(i);
                Point p2 = trail.get(i + 1);
                g2.drawLine(p1.x, p1.y, p2.x, p2.y);
            }
        }

        // Draw small red target ball until arrival
        if (hasTarget) {
            g.setColor(Color.RED);
            g.fillOval(
                targetX - targetRadius,
                targetY - targetRadius,
                targetRadius * 2,
                targetRadius * 2
            );
        }

        // Draw main blue ball centered at (ballX, ballY)
        g.setColor(Color.BLUE);
        g.fillOval(ballX - radius, ballY - radius, radius * 2, radius * 2);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Move a Ball");
        frame.add(new Week13());
        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}