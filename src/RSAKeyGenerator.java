import java.math.BigInteger;
import java.util.Random;

public class RSAKeyGenerator {
    public static void main(String[] args) {
        RSAKeyGenerator generator = new RSAKeyGenerator();
        generator.generateKeys();
    }

    private BigInteger p, q, n, e, d;

    public void generateKeys() {
        // Selezione dei numeri primi p e q
        p = BigInteger.probablePrime(16, new Random());
        q = BigInteger.probablePrime(16, new Random());

        // Calcolo di n = p * q
        n = p.multiply(q);

        // Calcolo di phi(n) = (p-1)*(q-1)
        BigInteger phi = p.subtract(BigInteger.ONE).multiply(q.subtract(BigInteger.ONE));

        // Selezione dell'esponente pubblico e
        e = new BigInteger("65537"); // Valore comune per e

        // Calcolo dell'esponente privato d
        d = e.modInverse(phi);

        System.out.println("Chiave pubblica: (n=" + n + ", e=" + e + ")");
        System.out.println("Chiave privata: (n=" + n + ", d=" + d + ")");
    }

    public BigInteger encrypt(BigInteger message) {
        return message.modPow(e, n);
    }

    public BigInteger decrypt(BigInteger ciphertext) {
        return ciphertext.modPow(d, n);
    }
}
