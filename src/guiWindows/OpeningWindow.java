package guiWindows;

import javax.swing.*;
import java.awt.*;

import managers.GUILogicManager;

public class OpeningWindow extends JFrame {

    public OpeningWindow() {
        // Defaults
        setTitle("Screen Time Manager");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 200);
        setLocationRelativeTo(null); // Centers window

        // Create label
        JLabel textBox = new JLabel("Welcome to my MVP!", SwingConstants.CENTER);
        JLabel dataBox = new JLabel("Here will be the Process", SwingConstants.CENTER);
        textBox.setFont(new Font("SansSerif", Font.BOLD, 24));

        // Create Buttons
        JButton startButton = new JButton("Start");
        JButton openSettingsButton = new JButton("Open Config Window");

        // Add listeners
        startButton.addActionListener(e -> {
            textBox.setText("Tracking window");
            GUILogicManager.createProcessTrackingThread(dataBox);
        });
        openSettingsButton.addActionListener(e -> {
            ConfigWindow configWindow = new ConfigWindow(this);
            configWindow.setVisible(true);
        });

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.add(startButton);
        buttonPanel.add(openSettingsButton);

        // 4. Add text to the center and buttons to the bottom of the frame
        setLayout(new BorderLayout(10, 10));
        add(textBox, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

}
