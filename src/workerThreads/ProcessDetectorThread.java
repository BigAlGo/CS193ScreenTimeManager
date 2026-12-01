package workerThreads;

import javax.swing.JLabel;

import managers.DataManager;
import managers.ProcessManager;
import storageTypes.TimeEntry;

public class ProcessDetectorThread implements Runnable {

    private volatile boolean isRunning;
    private Thread thread;
    private JLabel dataLabel;
    private String fileName;

    private long lastTimeNanos = 0;
    private double timeOnTask = 0;
    private String lastProcessName = null;
    private String lastWindowTitle = null;

    public ProcessDetectorThread(JLabel dataLabel, String fileName) {
        this.dataLabel = dataLabel;
        this.fileName = fileName;
        isRunning = false;
    }

    public synchronized void start() {
        if (isRunning) {
            return;
        }
        isRunning = true;
        thread = new Thread(this);
        thread.start();
    }

    // For saving while in the waiting period, see line 73 and 85
    @Override
    public void run() {
        run(false);
    }

    public void run(boolean stopEarly) {
        if (!stopEarly) {
            lastTimeNanos = System.nanoTime();
        }
        while (isRunning) {
            String pName = ProcessManager.getProcessName();
            String wTitle = ProcessManager.getWindowTitle();


            // if been on this task for longer than 30 sec, make a new
            // time entry down to a tenth of a second
            // else do nothing
            if (pName.equals(lastProcessName) && wTitle.equals(lastWindowTitle)) {
                // round to tenth of a second
                double thisTimeOnTask = Math.round((System.nanoTime() - lastTimeNanos) / 100_000_000.0) / 10.0;
                if (thisTimeOnTask > 0.5) {
                    timeOnTask += thisTimeOnTask;
                }

                TimeEntry entry = new TimeEntry(pName + "|" + wTitle, timeOnTask);
                // The HTML makes the text wrap
                dataLabel.setText("<html> Unwritten: " + entry + "</html>");

            } else if (timeOnTask > 30) {
                TimeEntry entry = new TimeEntry(pName + "|" + wTitle, timeOnTask);
                DataManager.appendEntry(fileName, entry);
                timeOnTask = 0;
                // The HTML makes the text wrap
                dataLabel.setText("<html>" + entry + "</html>");
            }

            if (stopEarly) {
                TimeEntry entry = new TimeEntry(pName + "|" + wTitle, timeOnTask);
                DataManager.appendEntry(fileName, entry);
                return;
            }
            lastProcessName = pName;
            lastWindowTitle = wTitle;

            lastTimeNanos = System.nanoTime();
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                run(true);
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    public boolean isRunning() {
        return isRunning;
    }

    public void stop() {
        isRunning = false;
        if (thread != null) {
            thread.interrupt();
        }
    }

}
