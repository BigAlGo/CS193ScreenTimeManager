import java.time.LocalDate;

import guiWindows.OpeningWindow;
import managers.DataManager;
import managers.GUIWindowManager;

class Main {
    public static void main(String[] args) {
        try {
            DataManager.INIT("PassW0rd #Safe");

            OpeningWindow mainWindow = new OpeningWindow();

            mainWindow.setVisible(true);
        } catch (Exception e) {
            GUIWindowManager.unExpectedClose();
            throw new RuntimeException("You failed", e);
        }
    }
}