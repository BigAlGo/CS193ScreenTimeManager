package storageTypes;

import java.util.ArrayList;

public enum EntryCategory {
    Work, Class, Fun, Other;
    public static EntryCategory toCategory(EntryType type) {
        switch (type) {
            case Fun:
            case Games:
            case Youtube:
            case Instagram:
            case TickTok:
                return Fun;

            case Work:
            case Email:
            case Coding:
            case Indeed:
                return Work;

            case Class:
                return Class;

            case AI:
                return Other;

            default:
                throw new RuntimeException("New uncategorized EntryType of name \"" + type + "\"");
        }
    }

    public static ArrayList<EntryType> getTypesInCategory(EntryCategory category) {
        ArrayList<EntryType> matches = new ArrayList<>();
        for (EntryType type : EntryType.values()) {
            if (toCategory(type) == category) {
                matches.add(type);
            }
        }
        return matches;
    }
}
