package vs.egoexplorer.action;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;

/**
 * Diese Klasse bietet Methoden zur Generierung eines Salts und zur Hash-Erstellung von Passwörtern
 * unter Verwendung des SHA-256-Algorithmus zur sicheren Speicherung in der Datenbank.
 * Erstellt mit Hilfe von:
 * {@link <a href="https://howtodoinjava.com/java/java-security/how-to-generate-secure-password-hash-md5-sha-pbkdf2-bcrypt-examples/">How to generate secure password hash examples</a>}.
 */
public class Password {
    private static final int SALT_LENGTH = 16;
    /**
     * Generiert ein zufälliges Salt, das für die Passwort-Hashing-Funktion verwendet wird.
     *
     * @return Ein Base64-kodiertes Salz.
     * @throws NoSuchAlgorithmException wenn der SecureRandom-Algorithmus nicht gefunden wird.
     */
    public static String generateSalt() throws NoSuchAlgorithmException {
        SecureRandom sr = SecureRandom.getInstanceStrong();
        byte[] salt = new byte[SALT_LENGTH];
        sr.nextBytes(salt);
        return Base64.getEncoder().encodeToString(salt);
    }
    /**
     * Erstellt einen SHA-256-Hash für ein gegebenes Passwort unter Verwendung des angegebenen Salzes.
     *
     * @param password Das zu hashende Passwort.
     * @param salt     Das verwendete Salz, Base64-kodiert.
     * @return Der Base64-kodierte Hash des Passworts.
     * @throws NoSuchAlgorithmException wenn der SHA-256-Algorithmus nicht gefunden wird.
     */
    public static String hashPassword(String password, String salt) throws NoSuchAlgorithmException {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        md.update(Base64.getDecoder().decode(salt));
        byte[] hashedPassword = md.digest(password.getBytes());
        return Base64.getEncoder().encodeToString(hashedPassword);
    }
}
