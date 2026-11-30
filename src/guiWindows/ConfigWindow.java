package guiWindows;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;

import managers.DataManager;
import storageTypes.ProcessConfiguration;
import storageTypes.ProcessConfigurationStorage;

public class ConfigWindow extends JDialog {

    public ConfigWindow(JFrame parent) {
        // 'true' makes it modal (blocks interaction with MainWindow until closed)
        super(parent, "Configurations\nImagine being able to change this", true);
        setSize(350, 450);
        setLocationRelativeTo(parent); // Centers over MainWindow
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        // Placeholder as I am out of time
        add(new JLabel("Imagine being able to change this", SwingConstants.CENTER));

        JPanel listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));

        ProcessConfigurationStorage allConfigs;
        try {
            allConfigs = DataManager.getAllProcessConfigs();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        for (ProcessConfiguration config : allConfigs.getAllConfigs()) {
            JLabel rowLabel = new JLabel(config.toString(), SwingConstants.CENTER);
            rowLabel.setFont(new Font("Monospaced", Font.PLAIN, 12));
            rowLabel.setAlignmentX(CENTER_ALIGNMENT);
            listPanel.add(rowLabel);
        }

        add(listPanel);
    }
}