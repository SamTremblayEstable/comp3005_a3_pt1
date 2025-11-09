import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.sql.Date;

import static org.junit.jupiter.api.Assertions.*;

class CommandParserTest {
    private static final String email = "john.doe@example.com" ;
    private static final String firstName = "John";
    private static final String lastName = "Doe";
    private static final Date enrollmentDate = Date.valueOf("2023-09-01");
    private static final int studentId = 1;
    private CommandParser p;

    ByteArrayInputStream inputStream;


    /**
     *This method sets the string s as the contents of System.in
     * @param s the string to be used to make the stream.
     */
    private void setInputStream(String s){
        byte[] buf = s.getBytes();
        inputStream = new ByteArrayInputStream(buf);
        System.setIn(inputStream);
    }

    @Test
    void correctGAS(){
        setInputStream("gas");
        p = new CommandParser();
        assertInstanceOf(GetAllStudentsCommand.class, p.getCommand());
    }

    @Test
    void incorrectGAS(){

    }

    @Test
    void correctAS(){
        setInputStream("as " + firstName +" " + lastName + " " + email + " " + enrollmentDate);
        p = new CommandParser();
        Command c = p.getCommand();
        assertInstanceOf(AddStudentCommand.class, c);
        AddStudentCommand ac = (AddStudentCommand) c;
        assertEquals(email, ac.getEmail());
        assertEquals(firstName, ac.getFirstName());
        assertEquals(lastName, ac.getLastName());
        assertEquals(enrollmentDate, ac.getEnrollmentDate());
    }

    @Test
    void incorrectAs(){

    }

    @Test
    void correctDS(){
        setInputStream("ds " + String.valueOf(studentId));
        p = new CommandParser();
        Command c = p.getCommand();
        assertInstanceOf(DeleteStudentCommand.class, c);
        DeleteStudentCommand dc = (DeleteStudentCommand) c;
        assertEquals(studentId, dc.getStudentId());
    }

    @Test
    void incorrectDS(){

    }

    @Test
    void correctUSE(){
        setInputStream("use " + String.valueOf(studentId) + " " + email);
        p = new CommandParser();
        Command c = p.getCommand();
        assertInstanceOf(UpdateStudentEmailCommand.class, c);
        UpdateStudentEmailCommand uc = (UpdateStudentEmailCommand) c;
        assertEquals(studentId, uc.getStudentId());
        assertEquals(email, uc.getEmail());
    }

    @Test
    void incorrectUSE(){

    }

}