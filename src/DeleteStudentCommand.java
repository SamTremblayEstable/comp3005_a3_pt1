public class DeleteStudentCommand {


    private final int studentId;

    public DeleteStudentCommand(int s){
        studentId = s;
    }
    public int getStudentId() {
        return studentId;
    }

}
