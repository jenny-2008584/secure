/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package secure;


import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class Securite {

    private static final int ITERATIONS = 600000;
    private static final int TAILLE_SEL = 16;
    private static final int TAILLE_HASH = 256;

    // Transformer le mot de passe en empreinte securisee
    public static String hacherMotDePasse(String motDePasse) {

        try {
            SecureRandom random = new SecureRandom();

            byte[] sel = new byte[TAILLE_SEL];
            random.nextBytes(sel);

            PBEKeySpec spec = new PBEKeySpec(
                motDePasse.toCharArray(),
                sel,
                ITERATIONS,
                TAILLE_HASH
            );

            SecretKeyFactory factory =
                SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");

            byte[] hash = factory.generateSecret(spec).getEncoded();
            spec.clearPassword();

            return ITERATIONS + "$"
                + Base64.getEncoder().encodeToString(sel) + "$"
                + Base64.getEncoder().encodeToString(hash);

        } catch (Exception e) {
            throw new IllegalStateException(
                "Erreur lors du hachage du mot de passe", e
            );
        }
    }

    // Verifier si le mot de passe est correct
    public static boolean verifierMotDePasse(
            String motDePasse,
            String motDePasseEnregistre) {

        try {
            String[] parties = motDePasseEnregistre.split("\\$");

            int iterations = Integer.parseInt(parties[0]);
            byte[] sel = Base64.getDecoder().decode(parties[1]);
            byte[] hashEnregistre =
                Base64.getDecoder().decode(parties[2]);

            PBEKeySpec spec = new PBEKeySpec(
                motDePasse.toCharArray(),
                sel,
                iterations,
                hashEnregistre.length * 8
            );

            SecretKeyFactory factory =
                SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");

            byte[] nouveauHash =
                factory.generateSecret(spec).getEncoded();

            spec.clearPassword();

            return java.security.MessageDigest.isEqual(
                hashEnregistre, nouveauHash
            );

        } catch (Exception e) {
            return false;
        }
    }
}

