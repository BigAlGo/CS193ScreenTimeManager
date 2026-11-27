package storageTypes;

import java.util.ArrayList;

public enum EntryCategory {
    Work, Class, Fun, Other;

    /**
     * Returns what category a type is in
     *
     * @param type the type to search for
     * @return The category the type is in
     */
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

    /**
     * Returns a list of all types in a category
     *
     * @param category the category to search for
     * @return An ArrayList of all types
     */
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
