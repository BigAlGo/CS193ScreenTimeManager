package storageTypes;

// Class to store each individual time entry
public class TimeEntry {
    // Type stores [processName]|[windowTitle]
    // i.e. chrome new tab chrome.exe|
    private String type;
    private double time;

    public TimeEntry(String type, double time) {
        this.type = type;
        this.time = time;
    }

    public TimeEntry() {
        this(null, 0);
    }

    public String getType() {
        return type;
    }

    public double getTime() {
        return time;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setTime(double time) {
        this.time = time;
    }

    public void addTime(double time) {
        this.time += time;
    }

    @Override
    public String toString() {
        return "Entry of type: \"" + type +
                "\" and of time: " + time + " Seconds";
    }

}
