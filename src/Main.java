import com.sun.jna.ptr.IntByReference;

import java.io.IOException;

class Main {
    public static void main(String[] args) {
        try {
            DataManager dataManager = new DataManager("PassW0rd #safe");

            System.out.println(ProcessManager.getProcessName());
            System.out.println(ProcessManager.getWindowTitle());

        } catch (Exception e) {
            throw new RuntimeException("You failed", e);
        }
    }
}