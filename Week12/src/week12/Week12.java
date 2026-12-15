package week12;

import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.*;

public class Week12 {
    
    public static int second = 0;
    public static int minute = 0;

    public static void main(String[] args) {
        
        JFrame f = new JFrame("Stopwatch with Recorded Times");
        f.setLayout(new GridLayout(1,3,15,10));
        
        JPanel leftPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        JLabel elapsedTime = new JLabel("Elapsed Time", SwingConstants.CENTER);
        JLabel l = new JLabel("00:00", SwingConstants.CENTER);
        l.setFont(new Font("SansSerif", Font.BOLD, 28));
        leftPanel.add(elapsedTime);
        leftPanel.add(l);

        JPanel p = new JPanel(new GridLayout(3, 1, 5, 5));
        JLabel control = new JLabel("Controls", SwingConstants.CENTER);
        JPanel buttonGrid = new JPanel(new GridLayout(2, 2, 6, 6));
        JButton start = new JButton("Start");
        JButton stop = new JButton("Stop");
        JButton record = new JButton("Record");
        JButton restart = new JButton("Restart");
        buttonGrid.add(start);
        buttonGrid.add(stop);
        buttonGrid.add(record);
        buttonGrid.add(restart);
        p.add(control);
        p.add(buttonGrid);
        p.add(new JLabel(""));

        JPanel rightPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        JLabel recorded = new JLabel("Recorded times", SwingConstants.CENTER);
        JTextArea area = new JTextArea(11, 15);
        area.setEditable(false);
        rightPanel.add(recorded);
        rightPanel.add(area);

        Timer timer = new Timer(1000, e -> {
            second++;
            if (second == 60) {
                minute++;
                second = 0;
            }
            String minText = (minute < 10 ? "0" : "") + minute;
            String secText = (second < 10 ? "0" : "") + second;
            l.setText(minText + ":" + secText);
        });

        start.addActionListener(e -> {
            if (!timer.isRunning()) {
                timer.start();
            }
        });

        stop.addActionListener(e -> timer.stop());

        record.addActionListener(e -> area.append(l.getText() + "\n"));

        restart.addActionListener(e -> {
            timer.stop();
            second = 0;
            minute = 0;
            l.setText("00:00");
            area.setText("");
            timer.start();
        });

        f.add(leftPanel);
        f.add(p);
        f.add(rightPanel);

        f.setSize(520, 260);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }
    
}
