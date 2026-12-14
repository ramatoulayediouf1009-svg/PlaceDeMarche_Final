
package sn.isep.util;

public class GenererHash {
    public static void main(String[] args) {
        String motDePasse = "Client@123";

        String hash = PasswordHasher.hash(
            motDePasse.toCharArray()
        );

        System.out.println("Hash du mot de passe :");
        System.out.println(hash);
    }
}
