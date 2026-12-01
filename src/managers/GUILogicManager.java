package managers;

import java.time.LocalDate;

import javax.swing.JLabel;

import workerThreads.ProcessDetectorThread;

/**
 * A class to work as a bridge between the GUI Window manager and Data Manager
 * Window manager will call this's functions
 * and this will call Data Manager functions
 */
public class GUILogicManager {

    private static ProcessDetectorThread pdThread = null;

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

    /**
     * Creates a new process detector thread and starts it
     *
     * @param dataLabel a label to report telemetry
     * @throws RuntimeException if you didn't stop the last thread yet;
     */
    public static void createProcessDetectorThread(JLabel dataLabel) {

        LocalDate today = LocalDate.now(); // system default time zone
        String formatDate = today.getMonthValue() + "-" + today.getDayOfMonth() + "-" + today.getYear();
        String fileName = formatDate + "S#" + DataManager.getNumberOfSessions();

        if (pdThread == null) {
            pdThread = new ProcessDetectorThread(dataLabel, fileName);
            pdThread.start();
        } else {
            throw new RuntimeException("Process detector thread already running");
        }
    }

    public static void stopProcessTrackingThread() {
        if (pdThread != null) {
            pdThread.stop();
            pdThread = null;
        }
    }

}
