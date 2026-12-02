package managers;// Test Class to test reading and writing to an external file
import com.google.gson.*;

import cryptography.XORCypherEncryption;
import cryptography.EncryptionType;

import storageTypes.ProcessConfiguration;
import storageTypes.ProcessConfigurationStorage;
import storageTypes.ScreenTimeSession;
import storageTypes.TimeEntry;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;
import java.util.ArrayList;
import java.util.stream.Stream;

public class DataManager {
    private static String key = null;

    private static Gson gson;
    private static EncryptionType encrypter;
    private static Path dataPath;

    /**
     * MUST be called before anything else
     * Makes sure the folder is created and
     * initializes all required variables
     *
     * @param tempKey The key used to encrypt the data files
     */
    public static void INIT(String tempKey) {
        dataPath = Path.of("data");
        gson = new Gson();
        encrypter = new XORCypherEncryption();
        key = tempKey;

        try { // Annoying exception that I have to handle
            if (!Files.exists(dataPath)) {
                Files.createDirectories(dataPath);
            }
        } catch (Exception e) {
            throw new RuntimeException("Can't throw", e);
        }

        // Creates a config file if it doesn't exist yet
        if (!Files.exists(dataPath.resolve("UserConfigs"))) {
            saveProcessConfigs(new ProcessConfigurationStorage());
        }
    }

    /**
     * Says if the session exists
     *
     * @param fileName The name of a file to check
     * @return true if session exists
     */
    public static boolean sessionExists(String fileName) {
        return Files.exists(dataPath.resolve(fileName));
    }


    /**
     * Adds an entry to fileName, or creates a new session if none exists yet
     *
     * @param fileName The name of a file to be added to
     * @param entries An arbitrary number of entries to add
     */
    public static void appendEntry(String fileName, TimeEntry... entries) {
        ScreenTimeSession currentSession;
        int firstToProcess;
        try {
            if (sessionExists(fileName)) {
                currentSession = getSession(fileName);
                firstToProcess = 0;
            } else {
                // if no file exists yet, create it and add rest later
                currentSession = new ScreenTimeSession(entries[0]);
                firstToProcess = 1;
            }

            ArrayList<TimeEntry> data = currentSession.getData();
            for (int i = firstToProcess; i < entries.length; i++) {
                TimeEntry incoming = entries[i];
                TimeEntry last = data.isEmpty() ? null : data.getLast();

                if (last != null && last.getType().equals(incoming.getType())) {
                    last.addTime(incoming.getTime());
                } else {
                    currentSession.addEntry(incoming);
                }
            }
        } catch (IOException e) {
            throw new RuntimeException("Can't throw");
        }

        setSession(fileName, currentSession);
    }

    /**
     * Will make a new file if it doesn't exist or replace the file
     *
     * @param fileName What the file will be named, or replace
     * @param session The session which stores the data
     */
    public static void setSession(String fileName, ScreenTimeSession session) {
        Path fullPath = dataPath.resolve(fileName);

        try {
            Files.deleteIfExists(fullPath);

            // Makes a more convenient JSON file rather than just an arbitrarily formatted string
            String plainTextJson = gson.toJson(session);
            String cypherText = encrypter.encryptSting(plainTextJson, key);

            // Creates file
            Files.createFile(fullPath);
            Files.writeString(fullPath, cypherText, StandardCharsets.UTF_8);
        } catch (Exception e) {
            throw new RuntimeException("Can't throw");
        }
    }


    /**
     * Gets a screenTimeSession object from the file system
     *
     * @param fileName the name of the file to pull from
     * @return A screenTimeSession object from the file named fileName
     * @throws IOException if fileName doesn't exist
     */
    public static ScreenTimeSession getSession(String fileName) throws IOException {

        Path fullPath = dataPath.resolve(fileName);
        String cypherText;

        // Gets string from file safely
        if (Files.exists(fullPath)) {
            cypherText = Files.readString(fullPath, StandardCharsets.UTF_8);
        } else {
            Path currentDir = dataPath.toAbsolutePath();
            throw new IOException("No file named \"" + fileName + "\" found in " + currentDir);
        }
        String plainText = encrypter.decryptSting(cypherText, key);

        return gson.fromJson(plainText, ScreenTimeSession.class);
    }

    public static void appendProcessConfigs(ProcessConfiguration... newProcessConfigs) throws IOException {
        ProcessConfigurationStorage allConfigs = getAllProcessConfigs();

        allConfigs.addNewConfig(newProcessConfigs);

        saveProcessConfigs(allConfigs);
    }
    public static void appendProcessConfigs(ProcessConfigurationStorage newProcessConfigStorage) throws IOException {
        ProcessConfigurationStorage allConfigs = getAllProcessConfigs();

        allConfigs.addOtherFullStorage(newProcessConfigStorage);

        saveProcessConfigs(allConfigs);
    }

    /**
     * Gets the ProcessConfigurationStorage file from the file system
     */

    public static ProcessConfigurationStorage getAllProcessConfigs() throws IOException {
        Path fullPath = dataPath.resolve("UserConfigs");
        String cypherText;

        // Return early with nothing added if the file doesn't exist yet
        if (!Files.exists(fullPath)) {
            return new ProcessConfigurationStorage();
        }
        cypherText = Files.readString(fullPath, StandardCharsets.UTF_8);
        String plainText = encrypter.decryptSting(cypherText, key);

        return gson.fromJson(plainText, ProcessConfigurationStorage.class);

    }
    /**
     * Saves the passed in ProcessConfigurationStorage as a new file
     */

    public static void saveProcessConfigs(ProcessConfigurationStorage allProcessConfigs) {
        Path fullPath = dataPath.resolve("UserConfigs");

        try {
            Files.deleteIfExists(fullPath);

            // Makes a more convenient JSON file rather than just an arbitrarily formatted string
            String plainTextJson = gson.toJson(allProcessConfigs);
            String cypherText = encrypter.encryptSting(plainTextJson, key);

            // Creates file
            Files.createFile(fullPath);
            Files.writeString(fullPath, cypherText, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new RuntimeException("Can't throw", e);
        }
    }

    /// Gets number of files in dataPath minus the config file
    public static int getNumberOfSessions() {
        try (Stream<Path> entries = Files.list(dataPath)) {
            return (int) entries.filter(Files::isRegularFile).count() - 1/*For the config file*/;
        } catch (IOException e) {
            throw new RuntimeException("Can't Throw");
        }
    }

}
