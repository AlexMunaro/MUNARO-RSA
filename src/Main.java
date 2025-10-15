import java.math.BigInteger;

public class Main {
    public static void main(String[] args) {
        RSAKeyGenerator generator = new RSAKeyGenerator();
        generator.generateKeys();

        // Esempio di cifratura e decifratura
        BigInteger message = new BigInteger("1234567890");
        System.out.println("Messaggio originale: " + message);

        BigInteger ciphertext = generator.encrypt(message);
        System.out.println("Messaggio cifrato: " + ciphertext);

        BigInteger decryptedMessage = generator.decrypt(ciphertext);
        System.out.println("Messaggio decifrato: " + decryptedMessage);
    }
}
