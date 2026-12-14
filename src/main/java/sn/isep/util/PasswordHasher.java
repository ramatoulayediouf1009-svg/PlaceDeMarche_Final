package sn.isep.util;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.SecureRandom;
import java.util.Base64;
/** Hachage PBKDF2-HMAC-SHA256 avec sel aléatoire. Format stockable : iterations$salt$hash. */
public final class PasswordHasher {
 private static final int ITERATIONS=210_000, KEY_BITS=256;
 private PasswordHasher(){}
 public static String hash(char[] password){
  if(password==null||password.length==0)throw new IllegalArgumentException("Mot de passe vide");
  byte[] salt=new byte[16];new SecureRandom().nextBytes(salt);
  byte[] derived=derive(password,salt,ITERATIONS);
  return ITERATIONS+"$"+Base64.getEncoder().encodeToString(salt)+"$"+Base64.getEncoder().encodeToString(derived);
 }
 public static boolean verify(char[] password,String encoded){
  try{String[] parts=encoded.split("\\$");if(parts.length!=3)return false;int rounds=Integer.parseInt(parts[0]);byte[] salt=Base64.getDecoder().decode(parts[1]);byte[] expected=Base64.getDecoder().decode(parts[2]);return java.security.MessageDigest.isEqual(expected,derive(password,salt,rounds));}catch(RuntimeException ex){return false;}
 }
 private static byte[] derive(char[] password,byte[] salt,int rounds){try{PBEKeySpec spec=new PBEKeySpec(password,salt,rounds,KEY_BITS);try{return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();}finally{spec.clearPassword();}}catch(Exception e){throw new IllegalStateException("PBKDF2 indisponible",e);}}
}
