package guiWindows;

import javax.swing.*;
import java.awt.*;

import managers.GUILogicManager;
import managers.GUIWindowManager;

public class OpeningWindow extends JFrame {

    private boolean isTracking = false;

    public OpeningWindow() {
        // Defaults
        setTitle("Screen Time Manager");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 200);
        setLocationRelativeTo(null); // Centers window
        setLayout(new BorderLayout(10, 10));

        // Create label
        JLabel textBox = new JLabel("Welcome to my MVP!", SwingConstants.CENTER);
        JLabel dataBox = new JLabel("Here will be the Process", SwingConstants.CENTER);
        textBox.setFont(new Font("SansSerif", Font.BOLD,  24));
        dataBox.setFont(new Font("SansSerif", Font.PLAIN, 12));

        // Create Buttons
        JButton startButton = new JButton("Start");
        JButton openSettingsButton = new JButton("Open Config Window");

        // Add listeners
        startButton.addActionListener(e -> {
            if (!isTracking) {
                textBox.setText("Tracking window");
                startButton.setText("Stop");
                GUILogicManager.createProcessDetectorThread(dataBox);
                isTracking = true;
            } else {
                textBox.setText("Welcome to my MVP!");
                startButton.setText("Start");
                GUILogicManager.stopProcessTrackingThread();
                isTracking = false;
            }
        });
        openSettingsButton.addActionListener(e -> {
            GUIWindowManager.openConfigWindow();
        });

        // Put data on frame
        JPanel dataPanel = new JPanel();
        dataPanel.setLayout(new BoxLayout(dataPanel, BoxLayout.Y_AXIS));
        textBox.setAlignmentX(Component.CENTER_ALIGNMENT);
        dataBox.setAlignmentX(Component.CENTER_ALIGNMENT);
        dataPanel.add(textBox);
        dataPanel.add(dataBox);

        // Put buttons on frame
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.add(startButton);
        buttonPanel.add(openSettingsButton);
        add(buttonPanel, BorderLayout.SOUTH);
        add(dataPanel, BorderLayout.CENTER);
    }

}
