package week11;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Graphics;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.Timer;

class LightPanel extends JPanel {

    int phase = 0;   // 0: Red, 1: Yellow, 2: Green
    int sec = 10;    // remaining seconds (starts at Red 10)
    JLabel label;
    Timer timer;

    LightPanel(JLabel label) {
        this.label = label;
        label.setText("Red " + sec);

        timer = new Timer(1000, e -> {
            sec--;

            if (sec == 0) {
                if (phase == 0) {
                    phase = 1;
                    sec = 3;
                } else if (phase == 1) {
                    phase = 2;
                    sec = 7;
                } else {
                    phase = 0;
                    sec = 10;
                }
                repaint();
            }

            if (phase == 0) {
                label.setText("Red " + sec);
            } else if (phase == 1) {
                label.setText("Yellow " + sec);
            } else {
                label.setText("Green " + sec);
            }
        });
        timer.start();
    }

    void restart() {
        phase = 0;
        sec = 10;
        label.setText("Red 10");
        repaint();
        timer.restart();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Housing
        g.setColor(Color.BLACK);
        g.fillRect(50, 10, 60, 160);

        // Red
        if (phase == 0) {
            g.setColor(Color.RED);
        } else {
            g.setColor(Color.RED.darker().darker());
        }
        g.fillOval(60, 20, 40, 40);

        // Yellow
        if (phase == 1) {
            g.setColor(Color.YELLOW);
        } else {
            g.setColor(Color.YELLOW.darker().darker());
        }
        g.fillOval(60, 65, 40, 40);

        // Green
        if (phase == 2) {
            g.setColor(Color.GREEN);
        } else {
            g.setColor(Color.GREEN.darker().darker());
        }
        g.fillOval(60, 115, 40, 40);
    }
}

public class Week11 {

    public static void main(String[] args) {
        
        JFrame f = new JFrame("Traffic Light");
        f.setLayout(new BorderLayout());

        JLabel label = new JLabel("Red 10");
        LightPanel p = new LightPanel(label);

        JButton button = new JButton("Restart");
        button.addActionListener(e -> p.restart());

        JPanel bottom = new JPanel(new FlowLayout());
        bottom.add(button);
        bottom.add(label);

        f.add(p, BorderLayout.CENTER);
        f.add(bottom, BorderLayout.SOUTH);

        f.setSize(320, 450);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
        
    }
    
}
