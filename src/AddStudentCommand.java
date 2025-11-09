import java.sql.Date;

/**
 * This class encapsulates the data needed to add a student to the db
 */
public class AddStudentCommand extends Command {

    private final String lastName;
    private final String firstName;
    private final String email;
    private final Date enrollmentDate;

    public AddStudentCommand(String f, String l, String e, Date enrollmentDate){
        firstName = f;
        lastName = l;
        email = e;
        this.enrollmentDate = enrollmentDate;
    }

    public String getLastName() {
            return lastName;
        }

        public String getFirstName() {
            return firstName;
        }

        public String getEmail() {
            return email;
        }

        public Date getEnrollmentDate() {
            return enrollmentDate;
        }



}