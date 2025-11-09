public class AddStudentCommand extends Command {

    private final String lastName;
    private final String firstName;
    private final String email;
    private final String enrollmentDate;

    public AddStudentCommand(String f, String l, String e, String enrollmentDate){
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

        public String getEnrollmentDate() {
            return enrollmentDate;
        }



}