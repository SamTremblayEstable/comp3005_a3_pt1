public class DeleteStudentCommand extends Command{


    private final int studentId;

    public DeleteStudentCommand(int s){
        studentId = s;
    }
    public int getStudentId() {
        return studentId;
    }

}
