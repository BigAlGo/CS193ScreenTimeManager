package managers;

import com.sun.jna.platform.win32.*;
import com.sun.jna.platform.win32.WinDef.HWND;
import com.sun.jna.ptr.IntByReference;

/**
 * A very complex class that uses jna to quickly create and resolve Window's
 * command line commands to get information about the current window
 */
public class ProcessManager {
    /**
     * Creates a Kernel window to get the current foreground window
     *
     * @return a string containing the name of the file
     * which created the foreground process, includes .exe
     */
    public static String getProcessName() {
        HWND currentWindow = getHandleToWindow();

        // Converts the "handle to a window" (HWND) to the thread ID that created it
        IntByReference processID = new IntByReference();
        User32.INSTANCE.GetWindowThreadProcessId(currentWindow, processID);

        // Creates a kernel that queries what program is related to the processID
        WinNT.HANDLE process = Kernel32.INSTANCE.OpenProcess(
                WinNT.PROCESS_QUERY_LIMITED_INFORMATION,
                false,
                processID.getValue()
        );

        // Makes the char buffer the typical size of path limits
        char[] buffer = new char[1024];
        IntByReference size = new IntByReference(buffer.length);

        // Puts the full process name in the buffer
        if (!Kernel32.INSTANCE.QueryFullProcessImageName(process, 0, buffer, size)) {
            throw new RuntimeException("Error getting process name.\nPossible issues include:\nInsufficient permissions\nInvalid or closed handle\nPath to Process too long\nSwitched process mid-call");
        }
        String fullPath = new String(buffer, 0, size.getValue());

        // Cuts everything except for the last .exe from the name
        return fullPath.substring(fullPath.lastIndexOf('\\') + 1);
    }


    /**
     * Gets the title of the current window, the text that shows above the
     * window in the alt-tab menu
     *
     * @return a string containing the title
     */
    public static String getWindowTitle() {
        HWND currentWindow = getHandleToWindow();

        // Creates a char buffer of the correct size for the window title
        int length = User32.INSTANCE.GetWindowTextLength(currentWindow);
        char[] titleBuffer = new char[length + 1];

        // Gets the actual size of the title buffer
        int copied = User32.INSTANCE.GetWindowText(currentWindow, titleBuffer, titleBuffer.length);
        return new String(titleBuffer, 0, copied);
    }

    /**
     * Gets the handle to the current window
     *
     * @return a HWND object with the current window
     */
    public static HWND getHandleToWindow() {
        HWND currentWindow = User32.INSTANCE.GetForegroundWindow();
        if (currentWindow == null) {
            throw new RuntimeException("Error with getting handle of current window");
        }
        return currentWindow;
    }

    // Tests of titles in different browsers

    //chrome: (chromium based browser)
    //Canvas Login | Instructure - Google Chrome

    //opera: (another chromium based browser)
    //Canvas Login | Instructure - Opera

    //firefox: (non-chromium based browser)
    //Canvas Login | Instructure — Mozilla Firefox

    //pale moon (A random non-chromium browser, Gecko)
    //Canvas Login | Instructure - Pale Moon
}
