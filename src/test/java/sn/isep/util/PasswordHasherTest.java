package sn.isep.util;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class PasswordHasherTest {
 @Test void hashEtVerification(){char[] secret="MotDePasse!2026".toCharArray();String hash=PasswordHasher.hash(secret);assertNotEquals("MotDePasse!2026",hash);assertTrue(PasswordHasher.verify(secret,hash));assertFalse(PasswordHasher.verify("autre".toCharArray(),hash));}
 @Test void deuxHashOntDesSelsDifferents(){String a=PasswordHasher.hash("secret".toCharArray());String b=PasswordHasher.hash("secret".toCharArray());assertNotEquals(a,b);assertTrue(PasswordHasher.verify("secret".toCharArray(),a));}
}
