package managers;

import javax.swing.JLabel;

/**
 * A class to work as a bridge between the GUI Window manager and Data Manager
 * Window manager will call this's functions
 * and this will call Data Manager functions
 */
public class GUILogicManager {

    /**
     * Main new config function
     * pass in null to any variables that the user doesn't specify,
     * only for windowName and category
     *
     * @param windowName The name of the window
     * @param processTitle The title of the process
     * @param type the type as a string
     * @param category the category as a string
     */
    public static void addNewConfiguration(String windowName, String processTitle, String type, String category) {
        if (processTitle == null ) {
            throw new IllegalArgumentException("Must enter a processTitle");
        }
        if (type == null) {
            throw new IllegalArgumentException("Must enter a type");
        }
    }

    public static void createProcessTrackingThread(JLabel dataLabel) {

    }

}
