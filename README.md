**Student: Moses Liang 101370506**
**Instructions:**

1. Ensure the database is setup with the proper schema from specs
2. connect the postgresSQL port and configure the connection in PostgreSQLJDBCConnection.java
3. Run these in terminal:
<!-- go into correct directory and compile/execture code in the same command! -->
- cd COMP3005Q1/student

- mvn compile exec:java

YOUTUBE VIDEO: https://youtu.be/eBOyStidYCc?si=Jc36hphpHPR7EcGE

**Function Explanations:**

**All of these are methods as a part of src/main/StudentActions.java**
- App.java is where main is, where we execute these methods
- PostgreSQLJDBCConnection.java is where the function to connect to postgres is done

**getAllStudents()**
- The R part of CRUD, using a SQL query after the connection to the postgres db to read all students and their attributes.
- No parameters, and we aren't returning anything, just printing all students we retrieve.
- if we get nothign in our result set then we inform the user that something went wrong w our query.

**addStudent(first_name, last_name, email, enrollment_date)**
- The C part of CRUD, we are using a sql INSERT INTO to add a new user with the given parameters to our db.
- The parameters are all regular strings that we pass into the table as our user.
- if now rows are updated or our result set has nothing in it we inform the user that something may have failed.

**updateStudentEmail(student_id, new_email)**
- The U part of CRUD, using a sql UPDATE and then filtering to the specific student using a WHERE clause
- once we find the student, after error checking we update the studetn with the new email.
- params are just the student_id and new email as int and string, respectively.
- if no rows are updated from our result we know something went wrong and inform the user.

**deleteStudent(student_id)**
- The D part of CRUD, using a sql DELETE, again, filtering to the specific student and running it
- If no row is deleted, as part of our error checking, we inform the user.
- param is just an int as a student id that we use for finding the user.