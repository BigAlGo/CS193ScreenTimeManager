package cryptography;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;

// Uses a simple XOR to encrypt a given string.
public class XORCypherEncryption implements EncryptionType{
    // Can be used as either encrypt or decrypt as it is symmetrical
    // nether planText or Key can be null
    // key must not be empty
    public String encryptSting(String plainText, String key) {
        checkInputs(plainText, key);

        byte[] inputBytes = plainText.getBytes(StandardCharsets.UTF_8);
        byte[] outputBytes = xorBytes(inputBytes, key);

        // Needs to be in base 64 as many xors will be out of regular ascii range
        return Base64.getEncoder().encodeToString(outputBytes);
    }

    public String decryptSting(String cypherText, String key) {
        checkInputs(cypherText, key);

        byte[] inputBytes = Base64.getDecoder().decode(cypherText);
        byte[] outputBytes = xorBytes(inputBytes, key);

        return new String(outputBytes, StandardCharsets.UTF_8);
    }

    private byte[] xorBytes(byte[] inputBytes, String key) {
        // Convert list to arraylist to be able to expand it
        byte[] keyBytesList = key.getBytes(StandardCharsets.UTF_8);
        ArrayList<Byte> keyBytesArray = new ArrayList<>();

        while (keyBytesArray.size() < inputBytes.length) {
            for (byte b : keyBytesList) {
                keyBytesArray.add(b);
            }
        }

        byte[] outputBytes = new byte[inputBytes.length];
        for (int i = 0; i < inputBytes.length; i++) {
            outputBytes[i] = (byte) (inputBytes[i] ^ keyBytesArray.get(i));
        }
        return outputBytes;
    }

    private void checkInputs(String text, String key) {
        if (key == null || text == null || key.isEmpty()) {
            throw new IllegalArgumentException("Error with encrypt string XOR");
        }

    }
}
