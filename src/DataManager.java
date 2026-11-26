// Test Class to test reading and writing to an external file
import com.google.gson.*;

import cryptography.XORCypherEncryption;
import cryptography.EncryptionType;

import storageTypes.ScreenTimeSession;
import storageTypes.TimeEntry;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;
import java.nio.file.Paths;

public class DataManager {
    private final String key;

    private Gson gson;
    private EncryptionType encrypter;

    public DataManager(String key) throws IOException {
        if ( getDataPath().getParent() != null) {
            Files.createDirectories(getDataPath().getParent());
        }
        gson = new Gson();
        encrypter = new XORCypherEncryption();

        this.key = key;
    }

    private Path getDataPath() {
        return Path.of("data");
    }

    public void appendEntry(String fileName, TimeEntry... entries) throws IOException {
        ScreenTimeSession currentSession = getSession(fileName);
        currentSession.addEntry(entries);
        setSession(fileName, currentSession);
    }

    // Will make a new file if it doesn't exist or replace the file
    public void setSession(String fileName, ScreenTimeSession session) throws IOException {
        Path fullPath = getDataPath().resolve(fileName);

        Files.deleteIfExists(fullPath);

        // Makes a more convenient JSON file rather than just an arbitrarily formatted string
        String plainTextJson = gson.toJson(session);
        String cypherText = encrypter.encryptSting(plainTextJson, key);

        // Creates file
        Files.createFile(fullPath);
        Files.writeString(fullPath, cypherText, StandardCharsets.UTF_8);
    }


    public ScreenTimeSession getSession() throws IOException {
        return getSession("Test file.dat");
    }
    public ScreenTimeSession getSession(String fileName) throws IOException {

        Path fullPath = getDataPath().resolve(fileName);
        String cypherText;

        // Gets string from file safely
        if (Files.exists(fullPath)) {
            cypherText = Files.readString(fullPath, StandardCharsets.UTF_8);
        } else {
            Path currentDir = Paths.get("").toAbsolutePath();
            throw new IOException("No file named \"" + fileName + "\" found in " + currentDir);
        }
        String plainText = encrypter.decryptSting(cypherText, key);

        return gson.fromJson(plainText, ScreenTimeSession.class);
    }

}
