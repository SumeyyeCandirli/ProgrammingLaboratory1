package labweek10;

import javax.swing.*;
import java.awt.event.*;

public class LabWeek10 {

    public static void main(String[] args) {
        
        JFrame frame = new JFrame("Workshop Registration");
        JPanel panel = new JPanel();

        JTextField nameField = new JTextField(15);
        
        String[] workshops = {"Robotics", "Design", "Coding"};
        JComboBox<String> workshopCombo = new JComboBox<>(workshops);
        workshopCombo.setSelectedIndex(-1);

        JRadioButton morningBtn = new JRadioButton("Morning");
        JRadioButton afternoonBtn = new JRadioButton("Afternoon");
        ButtonGroup sessionGroup = new ButtonGroup();
        sessionGroup.add(morningBtn);
        sessionGroup.add(afternoonBtn);

        JCheckBox kitCheck = new JCheckBox("Materials kit (+30 TL)");
        JLabel feeLabel = new JLabel("Total fee: 0 TL");
        JButton confirmBtn = new JButton("Confirm");
        JButton clearBtn = new JButton("Clear");
        JLabel warningLabel = new JLabel(" ");
        JTextArea summaryArea = new JTextArea(6, 20);
        summaryArea.setEditable(false);

        ItemListener feeUpdater = e -> {
            int idx = workshopCombo.getSelectedIndex();
            if (idx == -1) {
                feeLabel.setText("Total fee: 0 TL");
                return;
            }
            int fee = (idx == 0) ? 150 : (idx == 1) ? 100 : 120;
            if (kitCheck.isSelected()) fee += 30;
            feeLabel.setText("Total fee: " + fee + " TL");
        };

        workshopCombo.addItemListener(feeUpdater);
        kitCheck.addItemListener(feeUpdater);

        confirmBtn.addActionListener(e -> {
            String name = nameField.getText().trim();
            int idx = workshopCombo.getSelectedIndex();
            boolean hasSession = morningBtn.isSelected() || afternoonBtn.isSelected();

            if (name.isEmpty()) {
                warningLabel.setText("Enter participant name.");
                return;
            }
            if (idx == -1) {
                warningLabel.setText("Select a workshop.");
                return;
            }
            if (!hasSession) {
                warningLabel.setText("Select a session.");
                return;
            }

            warningLabel.setText(" ");
            String workshop = (String) workshopCombo.getSelectedItem();
            String session = morningBtn.isSelected() ? "Morning" : "Afternoon";
            String kit = kitCheck.isSelected() ? "Yes" : "No";
            String fee = feeLabel.getText().replace("Total fee: ", "");

            summaryArea.setText(
                "Name: " + name + "\n" +
                "Workshop: " + workshop + "\n" +
                "Session: " + session + "\n" +
                "Materials kit: " + kit + "\n" +
                "Total fee: " + fee
            );
        });

        clearBtn.addActionListener(e -> {
            nameField.setText("");
            workshopCombo.setSelectedIndex(-1);
            sessionGroup.clearSelection();
            kitCheck.setSelected(false);
            summaryArea.setText("");
            warningLabel.setText(" ");
            feeLabel.setText("Total fee: 0 TL");
        });

        panel.add(new JLabel("Participant name:"));
        panel.add(nameField);
        panel.add(new JLabel("Workshop:"));
        panel.add(workshopCombo);
        panel.add(new JLabel("Session:"));
        panel.add(morningBtn);
        panel.add(afternoonBtn);
        panel.add(kitCheck);
        panel.add(feeLabel);
        panel.add(confirmBtn);
        panel.add(clearBtn);
        panel.add(warningLabel);
        panel.add(new JScrollPane(summaryArea));

        frame.add(panel);
        frame.setSize(320, 420);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
    
}
