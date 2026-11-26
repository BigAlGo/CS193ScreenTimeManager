import java.io.IOException;

import storageTypes.EntryCategory;
import storageTypes.EntryType;
import storageTypes.ScreenTimeSession;
import storageTypes.TimeEntry;

class Main {
    public static void main(String[] args) {
        try {
            ScreenTimeSession session = new ScreenTimeSession();

            TimeEntry entry = new TimeEntry();
            entry.setType(EntryType.Youtube);
            entry.setTime(50);
            session.addEntry(entry);

            TimeEntry entry1 = new TimeEntry();
            entry1.setType(EntryType.Indeed);
            entry1.setTime(20);
            session.addEntry(entry1);

            TimeEntry entry2 = new TimeEntry();
            entry2.setType(EntryType.Work);
            entry2.setTime(10);
            session.addEntry(entry2);

            TimeEntry entry3 = new TimeEntry();
            entry3.setType(EntryType.Youtube);
            entry3.setTime(40);
            session.addEntry(entry3);


            DataManager dataManager = new DataManager("PassW0rd #safe");

            dataManager.setSession("Session1", session);

            entry.setType(EntryType.Games);
            entry.setTime(30);
            dataManager.appendEntry("Session1", entry);
            ScreenTimeSession endSession = dataManager.getSession("Session1");
            System.out.println(endSession);
            System.out.println("Fun Cat: 120 = " + endSession.getTimeInCategory(EntryCategory.Fun));
            System.out.println("You typ:  90 = " + endSession.getTimeInType(EntryType.Youtube));
            System.out.println("Ind typ:  20 = " + endSession.getTimeInType(EntryType.Indeed));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}