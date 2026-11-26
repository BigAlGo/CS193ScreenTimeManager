package cryptography;

public interface EncryptionType {
    public String encryptSting(String plainText, String key);
    public String decryptSting(String cypherText, String key);

}
