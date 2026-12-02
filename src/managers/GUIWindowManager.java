package managers;

import guiWindows.ConfigWindow;
import guiWindows.OpeningWindow;

/**
 * A class to manage the opening and closing of the GUI windows,
 * all logic except that should be abstracted out.
 */

public class GUIWindowManager {
    private static OpeningWindow mainWindow;
    private static ConfigWindow configWindow;

    public static void createMainWindow() {
        mainWindow = new OpeningWindow();
        mainWindow.setVisible(true);
    }
    public static void closeMainWindow() {
        mainWindow.dispose();
    }

    public static void openConfigWindow() {
        configWindow = new ConfigWindow(mainWindow);
        configWindow.setVisible(true);
    }

    public static void saveConfigWindow() {
        configWindow.dispose();
    }
    public static void closeConfigWindow() {
        configWindow.dispose();
    }

    /**
     * Resolves anything necessary on a crash or manual close
     */
    public static void unExpectedClose() {
        mainWindow.dispose();
        configWindow.dispose();
    }


}
