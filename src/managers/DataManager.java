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
import java.nio.file.Paths;
import java.util.ArrayList;

public class DataManager {
    private static String key = null;

    private static Gson gson;
    private static EncryptionType encrypter;
    private static Path dataPath;

    /**
     * MUST be called before anything else
     *
     * Makes sure the folder is created and
     * initializes all required variables
     *
     * @param tempKey The key used to encrypt the data files
     */
    public static void INIT(String tempKey) {
        dataPath = Path.of("data");

        try { // Annoying exception that I have to handle
            if (dataPath.getParent() != null) {
                Files.createDirectories(dataPath.getParent());
            }
        } catch (Exception e) {
            throw new RuntimeException("Can't throw");
        }


        gson = new Gson();
        encrypter = new XORCypherEncryption();

        key = tempKey;
    }

    /// A Function to return a path object of where we store all files


    /**
     * Adds an entry to fileName, or creates a new session if none exists yet
     *
     * @param fileName The name of a file to be added to
     * @param entries An arbitrary number of entries to add
     * @throws IOException Can't throw
     */
    public static void appendEntry(String fileName, TimeEntry... entries) throws IOException {
        ScreenTimeSession currentSession;
        try {
            currentSession = getSession(fileName);

            currentSession.addEntry(entries);
            setSession(fileName, currentSession);

        } catch (IOException e) {
            // if no file exists yet, create it
            ScreenTimeSession tempSession = new ScreenTimeSession(entries);
            setSession(fileName, tempSession);
        }
    }

    /**
     * Will make a new file if it doesn't exist or replace the file
     *
     * @param fileName What the file will be named, or replace
     * @param session The session which stores the data
     * @throws IOException
     */
    public static void setSession(String fileName, ScreenTimeSession session) throws IOException {
        Path fullPath = dataPath.resolve(fileName);

        Files.deleteIfExists(fullPath);

        // Makes a more convenient JSON file rather than just an arbitrarily formatted string
        String plainTextJson = gson.toJson(session);
        String cypherText = encrypter.encryptSting(plainTextJson, key);

        // Creates file
        Files.createFile(fullPath);
        Files.writeString(fullPath, cypherText, StandardCharsets.UTF_8);
    }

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
     *
     * Saves the passed in process manager as a new file
     */

    public static void saveProcessConfigs(ProcessConfigurationStorage allProcessConfigs) throws IOException {
        Path fullPath = dataPath.resolve("UserConfigs");

        Files.deleteIfExists(fullPath);

        // Makes a more convenient JSON file rather than just an arbitrarily formatted string
        String plainTextJson = gson.toJson(allProcessConfigs);
        String cypherText = encrypter.encryptSting(plainTextJson, key);

        // Creates file
        Files.createFile(fullPath);
        Files.writeString(fullPath, cypherText, StandardCharsets.UTF_8);

    }

}
