package storageTypes;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;

// Stores many different time entries with some helper functions
public class ScreenTimeSession implements Iterable<TimeEntry> {
    private ArrayList<TimeEntry> data;
    private double startTime;
    public ScreenTimeSession() {
        data = new ArrayList<>();
    }

    public ScreenTimeSession(TimeEntry... dataArray) {
        data = new ArrayList<>();
        data.addAll(Arrays.asList(dataArray));
    }

    public ScreenTimeSession(ArrayList<TimeEntry> data) {
        this.data = data;
    }

    public void setStartTime(double startTime) {
        this.startTime = startTime;
    }

    public double getStartTime() {
        return startTime;
    }

    public void addEntry(TimeEntry entry) {
        data.add(entry);
    }

    public void addEntry(TimeEntry... entries) {
        data.addAll(Arrays.asList(entries));
    }

    /// Returns a clone of data
    public ArrayList<TimeEntry> getData() {
        return new ArrayList<>(data);
    }

    /**
     * Returns a new screenTimeSession object by only including all
     * the objects of a certain type
     *
     * @param type The type to filter for
     * @return A new filtered screenTimeSession
     */
    public ScreenTimeSession getAllEntriesOfType(String type) {
        ScreenTimeSession typedData = new ScreenTimeSession();
        for (TimeEntry entry : data) {
            if (Objects.equals(entry.getType(), type)) {
                typedData.addEntry(entry);
            }
        }
        return typedData;
    }

    /**
     * Returns a new screenTimeSession object by only including all
     * the objects of a certain category
     *
     * @param category The category to filter for
     * @return A new filtered screenTimeSession
     */
    public ScreenTimeSession getAllEntriesOfCategory(String category) {
        ScreenTimeSession categorizedData = new ScreenTimeSession();
        for (TimeEntry entry : data) {

            if (entry.getType().equals(category)) {
                categorizedData.addEntry(entry);
            }
        }
        return categorizedData;
    }

    /**
     * Adds up all the time of a certain type from this object
     *
     * @param type The category to filter for
     * @return The cumulative time of all entries of type
     */
    public double getTimeInType(String type) {
        ScreenTimeSession typedData = getAllEntriesOfType(type);
        double cumulativeTime = 0;
        for (TimeEntry entry : typedData) {
            cumulativeTime += entry.getTime();
        }
        return cumulativeTime;
    }
    /**
     * Adds up all the time of a certain category from this object
     *
     * @param category The category to filter for
     * @return The cumulative time of all entries of type
     */
    public double getTimeInCategory(String category) {
        ScreenTimeSession categorizedData = getAllEntriesOfCategory(category);
        double cumulativeTime = 0;
        for (TimeEntry entry : categorizedData) {
            cumulativeTime += entry.getTime();
        }
        return cumulativeTime;
    }

    /**
     * Adds up all the time of all entries from this object
     *
     * @return The cumulative time
     */
    public double getAllTime() {
        double cumulativeTime = 0;
        for (TimeEntry entry : this) {
            cumulativeTime += entry.getTime();
        }
        return cumulativeTime;
    }


    /// Allows for direct use of this class in an enhanced for-loop
    @Override
    public Iterator<TimeEntry> iterator() {
        return data.iterator();
    }

    /// Creates a new line for each entry
    @Override
    public String toString() {
        String output = "Session of length " + getAllTime() + ", Entries listed below:\n";
        for (TimeEntry entry : this) {
            output += (entry + "\n");
        }
        output += ("End session");
        return output;
    }
}
