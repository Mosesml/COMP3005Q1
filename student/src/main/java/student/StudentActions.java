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
      System.out.println(
          result.getString("first_name") + ", " +
              result.getString("last_name") + ", " +
              result.getString("email") + ", " +
              result.getString("student_id") + ", " +
              result.getString("enrollment_date"));
    }
  }

  public static void addStudent(String first_name, String last_name, String email, String enrollment_date)
      throws SQLException {
    Connection conn = PostgreSQLJDBCConnection.getConnection();

    String insertSQLString = "INSERT INTO students (first_name, last_name, email, enrollment_date)" +
        "VALUES (?, ?, ?, ?)";

    PreparedStatement statement = conn.createStatement();

    statement.setString(1, first_name);
    statement.setString(2, last_name);
    statement.setString(3, email);
    statement.setDate(4, Date.valueOf(enrollment_date));

    int rowsInserted = statement.executeUpdate(insertSQLString);
  }

  public static void updateStudentEmail(student_id, new_email) throws SQLException {

  }
}