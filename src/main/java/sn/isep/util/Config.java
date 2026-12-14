package sn.isep.util;
import java.io.InputStream;
import java.util.Properties;
public final class Config {
 private static final Properties P = new Properties();
 static { try(InputStream in=Config.class.getClassLoader().getResourceAsStream("config.properties")) { if(in!=null) P.load(in); } catch(Exception e){ throw new ExceptionInInitializerError(e); } }
 private Config(){}
 public static String get(String key,String fallback){ return P.getProperty(key,fallback); }
}
