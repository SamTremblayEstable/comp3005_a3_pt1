import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.*;
import java.util.Scanner;

/**
 * This class is used to interface with the database and execute the required CRUD operations
 */
public class DBController {

    private Connection con; //database connection

    public DBController(){
        //setup the connection
        String[] envVars = getEnvVars();
        connect(envVars[0], envVars[1], envVars[2]);
    }

    /**
     * handle the user command
     * @param c the user command ot be handled
     * @return true if the command went ahead without issue, false otherwise
     */
    public boolean handleCommand(Command c){
        if (c instanceof AddStudentCommand){
            return addStudent((AddStudentCommand) c);
        }
        else if (c instanceof GetAllStudentsCommand){
            return getAllStudents();
        }
        else if (c instanceof DeleteStudentCommand){
            return deleteStudent((DeleteStudentCommand) c);
        }
        else if (c instanceof UpdateStudentEmailCommand){
            return updateStudentEmail((UpdateStudentEmailCommand) c);
        }
        return false;
    }

    /**
     * Add a student with the specified attributes to the table
     * @param c AddStudentCommand
     * @return true if no error occured
     */
    private boolean addStudent(AddStudentCommand c){
        String sql = "insert into students (first_name, last_name, email, enrollment_date) values (?, ?, ?, ?)";
        try(PreparedStatement pstmt = con.prepareStatement(sql)){
            pstmt.setString(1, c.getFirstName());
            pstmt.setString(2, c.getLastName());
            pstmt.setString(3, c.getEmail());
            pstmt.setDate(4, c.getEnrollmentDate());
            int i = pstmt.executeUpdate();
            System.out.println(i + " rows inserted");
        }catch (Exception e){
            System.err.println("Error executing addStudent");
            throw new RuntimeException(e);
        }

        return true;
    };

    /**
     * Get all the rows from the students table and print them out to the console
     * @return true if no errors occur
     */
    private boolean getAllStudents(){
        String sql = "select * from students";
        try{
            ResultSet rs = con.createStatement().executeQuery(sql);
            //print out the header
            System.out.println("studentId\tfirst_name\tlast_name\temail\tenrollment_date");
            //print out the rows
            while (rs.next()){
                System.out.println(
                        rs.getInt("student_id") + "\t"
                        + rs.getString("first_name") + "\t"
                        + rs.getString("last_name") + "\t"
                        + rs.getString("email") + "\t"
                        + rs.getDate("enrollment_date")
                );
            }
        }catch (Exception e){
            System.err.println("Error executing addStudent");
            throw new RuntimeException(e);
        }

        return true;
    }

    /**
     * Delete the specified student from the students table
     * @param c DeleteStudent Command
     * @return true if no errors occur
     */
    private boolean deleteStudent(DeleteStudentCommand c){
        String sql = "delete from students where student_id=?";
        try(PreparedStatement pstmt = con.prepareStatement(sql)){
            pstmt.setInt(1, c.getStudentId());
            int i = pstmt.executeUpdate();
            System.out.println(i + " rows deleted");
        }catch (Exception e){
            System.err.println("Error executing addStudent");
            throw new RuntimeException(e);
        }

        return true;
    }

    /**
     * Execute a prepared SQL statement to update a student's email
     * @param c UpdateStudentEmail command
     * @return true if no error occured
     */
    private boolean updateStudentEmail(UpdateStudentEmailCommand c){
        String sql = "update students set email = ? where student_id = ?";
        try(PreparedStatement pstmt = con.prepareStatement(sql)){
            pstmt.setString(1, c.getEmail());
            pstmt.setInt(2, c.getStudentId());
            int i = pstmt.executeUpdate();
            System.out.println(i + " rows updated");
        }catch (Exception e){
            System.err.println("Error executing updateEmail");
            throw new RuntimeException(e);
        }

        return true;
    }

    /**
     * Connect to the specified db with specified credentials.
     * @param url the url to the postgres db. must have the dbname at the end
     * @param user the user with which to connect to postgres
     * @param pw the password for the user
     */
    private void connect(String url,String user, String pw) {
        try {
            Class.forName("org.postgresql.Driver");
            con = DriverManager.getConnection(url, user, pw);
            System.out.println("Connected to " + url);
        }

        catch (SQLException e) {
            //try to connect again
            try{
                con = DriverManager.getConnection(url, user, pw);
                System.out.println("Connected to " + url);
            }
            //cant continue if we fail to connect
            catch (SQLException e2){
                throw new RuntimeException(e2);
            }

        }
        //cannot continue if we cant load the driver class
        catch (ClassNotFoundException e){
            throw new RuntimeException(e);
        }
    }

    /**
     * reads each line of .env as a parameter of the connection
     * The parameters in .env should be in order at the start of the file:
     *  url
     *  user
     *  password
     * @return an array of the connection paramaters: [url, user, password]
     */
    private String[] getEnvVars(){
        File dotEnv = new File(".env");
        String[] envVars = new String[3];
        //read each line
        try (Scanner s = new Scanner(dotEnv)){
            for (int i = 0; i< 3; i++){
                envVars[i] = s.nextLine();
            }
        }
        //cannot continue without info to set up connection
        catch (FileNotFoundException e){
            System.err.println("could not load db url, username and password from .env");
            throw new RuntimeException(e);
        }
        return envVars;
    }
}
