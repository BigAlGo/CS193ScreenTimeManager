package workerThreads;

import javax.swing.JLabel;

import managers.DataManager;
import managers.ProcessManager;
import storageTypes.TimeEntry;

public class ProcessDetectorThread implements Runnable {

    private static final long millisInterval = 5000;
    private static final double minTaskSec = 30;

    private volatile boolean isRunning;
    private Thread thread;
    private JLabel dataLabel;
    private String fileName;

    private long lastTimeNanos = 0;
    private double timeOnTask = 0;
    private double unsavedTime = 0;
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

    @Override
    public void run() {
        run(false);
    }

    public void run(boolean stopEarly) {
        if (stopEarly) {
            if (lastProcessName == null) {
                return; // never started, nothing to flush
            }
            // Credit the partial interval to the last task we actually saw
            countTime(takeElapsed());
            return;
        }

        lastProcessName = ProcessManager.getProcessName();
        lastWindowTitle = ProcessManager.getWindowTitle();
        timeOnTask = 0;
        unsavedTime = 0;
        lastTimeNanos = System.nanoTime();

        while (isRunning) {
            try {
                Thread.sleep(millisInterval);
            } catch (InterruptedException e) {
                break; // goes to below to recall
            }

            String pName = ProcessManager.getProcessName();
            String wTitle = ProcessManager.getWindowTitle();
            double delta = takeElapsed();

            if (pName.equals(lastProcessName) && wTitle.equals(lastWindowTitle)) {
                countTime(delta);
            } else {
                // Task changed: report on the one that just ended, then start fresh
                TimeEntry finished = new TimeEntry(lastProcessName + "|" + lastWindowTitle, timeOnTask);
                String status = timeOnTask > minTaskSec ? "Saved: " : "Discarded (under 30s): ";
                setLabel(status + finished);

                timeOnTask = 0;
                unsavedTime = 0;
                lastProcessName = pName;
                lastWindowTitle = wTitle;
            }
        }

        run(true); // interrupted or stopped: save the partial interval
    }

    /**
     *  Seconds since the last call, rounded to a tenth.
     */
    private double takeElapsed() {
        long now = System.nanoTime();
        double seconds = Math.round((now - lastTimeNanos) / 100_000_000.0) / 10.0;
        lastTimeNanos = now;
        return seconds;
    }

    /**
     * Adds delta seconds to the current task, writing to disk once past the threshold.
     */
    private void countTime(double delta) {
        String task = lastProcessName + "|" + lastWindowTitle;
        timeOnTask += delta;

        if (timeOnTask > minTaskSec) {
            // Writes the held-back backlog plus this delta exactly once
            save(new TimeEntry(task, unsavedTime + delta));
            unsavedTime = 0;
            setLabel(new TimeEntry(task, timeOnTask).toString());
        } else {
            unsavedTime += delta;
            setLabel("Unwritten: " + new TimeEntry(task, timeOnTask));
        }
    }

    private void save(TimeEntry entry) {
        DataManager.appendEntry(fileName, entry);
    }

    private void setLabel(String text) {
        dataLabel.setText("<html>" + text + "</html>");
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