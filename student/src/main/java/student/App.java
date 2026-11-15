package student;

import java.sql.Connection;
import java.sql.SQLException;
import java.text.DateFormat;

public class App {
    public static void main(String[] args) throws SQLException {

        try {
            StudentActions.getAllStudents();

            StudentActions.addStudent("Moses", "Liang", "moses@gmail.com", "2026-02-02");

            System.out.println("\nStudents after insertion:\n");
            StudentActions.getAllStudents();

            StudentActions.updateStudentEmail(1, "mosesliang@gmail.com");

            System.out.println("\nStudents after updating:\n");
            StudentActions.getAllStudents();

            StudentActions.deleteStudent(4);

            System.out.println("\nStudents after deleting:\n");
            StudentActions.getAllStudents();


        } catch (SQLException e) {
            System.out.println("DB operation failed");
        } catch (IllegalArgumentException e) {
            System.out.println("Failed input")
        }
        
    }
}
