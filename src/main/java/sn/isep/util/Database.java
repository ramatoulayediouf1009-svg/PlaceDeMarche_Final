package sn.isep.util;
import java.sql.*;
public final class Database {
 private Database(){}
 public static Connection getConnection() throws SQLException {
  return DriverManager.getConnection(Config.get("db.url",""),Config.get("db.user","root"),Config.get("db.password",""));
 }
}
