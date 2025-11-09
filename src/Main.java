public class Main {
    public static void main(String[] args){
        DBController cont = new DBController();
        CommandParser p = new CommandParser();
        Command com = new GetAllStudentsCommand();
        p.printHelp();
        //REPL
        while(true){
            com = p.getCommand();
            if(com instanceof QuitCommand){
                break;
            }
            cont.handleCommand(com);
        }
    }
}
