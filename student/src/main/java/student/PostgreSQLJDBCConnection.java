package student;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class PostgreSQLJDBCConnection {
  public static Connection getConnection() throws SQLException {
    // JDBC & Database credentials
    String url = "jdbc:postgresql://localhost:5433/students";
    String user = "postgres";
    String password = "";

    try { // Load PostgreSQL JDBC Driver
      Class.forName("org.postgresql.Driver");
      // Connect to the database
      Connection conn = DriverManager.getConnection(url, user, password);
      if (conn != null) {
        System.out.println("Connected to PostgreSQL successfully!");
      } else {
        System.out.println("Failed to establish connection.");
      } // Close the connection (in a real scenario, do this in a finally
      return conn;
    } catch (ClassNotFoundException | SQLException e) {
      e.printStackTrace();
      return null;
    }
  }
}
