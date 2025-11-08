/**
 * clas encapsulating update student email args
 */
public class UpdateStudentEmailCommand extends Command {
    private final int studentId;
    private final String email;


    public UpdateStudentEmailCommand(int s, String e) {
        studentId = s;
        email = e;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getEmail() {
        return email;
    }

}
