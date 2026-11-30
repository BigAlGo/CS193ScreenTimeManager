package managers;

import javax.swing.JFrame;
import javax.swing.JLabel;

public class ProcessDetectorThread implements Runnable {

    private boolean isRunning;
    private Thread thread;
    private JLabel dataLabel;

    public ProcessDetectorThread(JLabel dataLabel) {
        this.dataLabel = dataLabel;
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
        while (isRunning) {

            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    public void stop() {
        isRunning = false;
        if (thread != null) {
            thread.interrupt();
        }
    }

}
