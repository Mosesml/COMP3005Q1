package student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;
import java.sql.Date;

public class StudentActions {
  public static void getAllStudents() throws SQLException {
    // try for connection checking for any errors
    try (Connection conn = PostgreSQLJDBCConnection.getConnection()) {
      // create statement using createStatement
      Statement statement = conn.createStatement();
      // Add string to statement and execute saving result in a ResultSet
      ResultSet result = statement.executeQuery("SELECT * FROM students");
      // loop through the result set/output of query
      while (result.next()) {
        // Print everything to terminal using getStrings with the correct column names
        System.out.println(
            result.getString("first_name") + ", " +
                result.getString("last_name") + ", " +
                result.getString("email") + ", " +
                result.getString("student_id") + ", " +
                result.getString("enrollment_date"));
      }
    }
  }

  public static void addStudent(String first_name, String last_name, String email, String enrollment_date)
      throws SQLException {
    // use try for chekcing for errors
    String insertSQLString = "INSERT INTO students (first_name, last_name, email, enrollment_date)" +
        "VALUES (?, ?, ?, ?)";
    try (Connection conn = PostgreSQLJDBCConnection.getConnection()) {
      // string with prepare statemetn for later with ? to prevent sql injection +
      // efficiency

      PreparedStatement statement = conn.prepareStatement(insertSQLString);
      // set the values in ? ? ? ?
      statement.setString(1, first_name);
      statement.setString(2, last_name);
      statement.setString(3, email);
      statement.setDate(4, Date.valueOf(enrollment_date));
      // find the rows that we inserted into
      int rowsInserted = statement.executeUpdate();

      if (rowsInserted > 0) {
        System.out.println("Successfully inserted");
      } else {
        System.out.println("Failed to insert");
      }
    }

  }

  public static void updateStudentEmail(int student_id, String new_email) throws SQLException {
    // sql where clause to only update the given id
    String sqlStringUpdate = "UPDATE students SET email = ? WHERE student_id = ?";
    // use try for sqlexception error handling for connection
    try (Connection conn = PostgreSQLJDBCConnection.getConnection()) {
      // statement with prepare statement iwth the string we just made
      PreparedStatement sqlStatement = conn.prepareStatement(sqlStringUpdate);
      // set the question marks to the given vars
      sqlStatement.setString(1, new_email);
      sqlStatement.setInt(2, student_id);

      int rowsUpdated = sqlStatement.executeUpdate();

      // Error handling: if we dont have a single row updated we failed
      if (rowsUpdated > 0) {
        System.out.println("Student email updated");
      } else {
        System.out.println("No student with that ID");
      }
    }
  }

  public static void deleteStudent(int student_id) throws SQLException {
    // sql where clause for deleting
    String sqlStringDelete = "DELETE FROM students WHERE student_id = ?";
    // use try for sqlexception error handling for connection
    try (Connection conn = PostgreSQLJDBCConnection.getConnection()) {
      // statement with prepare statement with the string we just created
      PreparedStatement sqlStatement = conn.prepareStatement(sqlStringDelete);
      // set the student to the given id
      sqlStatement.setInt(1, student_id);

      int rowsDeleted = sqlStatement.executeUpdate();

      // Error handling: if we dont have a single row deleted we failed
      if (rowsDeleted > 0) {
        System.out.println("Student DELETED!");
      } else {
        System.out.println("No student with that ID");
      }
    }
  }
}