// Test Class to test reading and writing to an external file
import com.google.gson.*;

import cryptography.XORCypherEncryption;
import cryptography.EncryptionType;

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

    public DataManager(TimeEntry firstEntry, String key) throws IOException {
        if ( getDataPath().getParent() != null) {
            Files.createDirectories(getDataPath().getParent());
        }
        gson = new Gson();
        encrypter = new XORCypherEncryption();

        this.key = key;
        setEntry(firstEntry, "Test file.dat");
    }

    private Path getDataPath() {
        return Path.of("data");
    }

    // To be implemented
//    public void appendEntry(TimeEntry... text) {
//    }

    // Will make a new file if it doesn't exist or replace the file
    public void setEntry(TimeEntry entry, String title) throws IOException {
        Path fullPath = getDataPath().resolve(title);

        Files.deleteIfExists(fullPath);

        // Makes a more convenient JSON file rather than just an arbitrarily formatted string
        String plainTextJson = gson.toJson(entry);
        String cypherText = encrypter.encryptSting(plainTextJson, key);

        // Creates file
        Files.createFile(fullPath);
        Files.writeString(fullPath, cypherText, StandardCharsets.UTF_8);
    }


    public TimeEntry getEntry() throws IOException {
        return getEntry("Test file.dat");
    }
    public TimeEntry getEntry(String title) throws IOException {

        Path fullPath = getDataPath().resolve(title);
        String cypherText;

        // Gets string from file safely
        if (Files.exists(fullPath)) {
            cypherText = Files.readString(fullPath, StandardCharsets.UTF_8);
        } else {
            Path currentDir = Paths.get("").toAbsolutePath();
            throw new IOException("No file named \"" + title + "\" found in " + currentDir);
        }
        String plainText = encrypter.decryptSting(cypherText, key);

        return gson.fromJson(plainText, TimeEntry.class);
    }

}
