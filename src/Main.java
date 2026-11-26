import java.io.IOException;

import storageTypes.TimeEntry;

class Main {
    public static void main(String[] args) {
        try {
            TimeEntry entry = new TimeEntry();
            entry.setType("Hello, this is a test to see if forward and backward encryption works " +
                    "with long messages and special characters\n" +
                    "here is the 2nd line, there was a number, @ # . & ? \", there was a bunch of special characters, UPPERCASE");
            entry.setTime(69.420); // wonder how it will round or if it will

            DataManager dataManager = new DataManager(entry, "PassW0rd #safe");

            System.out.println(dataManager.getEntry());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}