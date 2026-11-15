package student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;

public class StudentActions {
  public static void getAllStudents() throws SQLException {
    Connection conn = PostgreSQLJDBCConnection.getConnection();

    Statement statment = conn.createStatement();
    ResultSet result = statment.executeQuery("SELECT * FROM students");

    while (result.next()) {
      System.out.println(result.getString("first_name"));
    }
  }
}