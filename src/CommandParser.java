import javax.swing.text.html.parser.Parser;
import java.sql.Array;
import java.sql.Date;
import java.util.Scanner;

/**
 * This class parses user commands from the cli
 */

public class CommandParser {
    public static enum Keywords {
        AS, //add student
        GAS, //get all students
        USE, //update student email
        DS, //delete student
        QUIT //exit REPL
    };
    private Scanner scanner;

    public CommandParser(){
    scanner = new Scanner(System.in);
    }

    public Command getCommand(){
        String line;

        String[] args = {};
        boolean isValid = false;
        while (!isValid){
            System.out.println("\nEnter a command: ");
            line = scanner.nextLine();
            args = line.split("\\s");
            if (!(isValid = commandIsValid(args))){
                printHelp();
            }
        }
        return parseCommand(args);
    }

    private Command parseCommand(String[] args){
        Keywords commandType = Keywords.valueOf(args[0].strip().toUpperCase());
        switch (commandType){
            case Keywords.AS:
                return makeAS(args);

            case Keywords.DS:
                return makeDS(args);

            case Keywords.GAS:
                return new GetAllStudentsCommand();

            case Keywords.USE:
                return makeUSE(args);

            case Keywords.QUIT:
                return new QuitCommand();

            default:
                throw new IllegalArgumentException("invalid command type");
        }
    }

    private AddStudentCommand makeAS(String[] args){
        return new AddStudentCommand(args[1],args[2], args[3], Date.valueOf(args[4]));
    }

    private DeleteStudentCommand makeDS(String[] args){
        return new DeleteStudentCommand(Integer.parseUnsignedInt(args[1]));
    }

    private UpdateStudentEmailCommand makeUSE(String[] args){
        return new UpdateStudentEmailCommand(Integer.parseUnsignedInt(args[1]), args[2]);
    }


    private boolean commandIsValid(String[] args){
        //first word must be a command kw
        Keywords commandType;
        try {
             commandType = Keywords.valueOf(args[0].strip().toUpperCase());
        } catch (IllegalArgumentException e) {
            return  false;
        }

        switch (commandType){
            case Keywords.AS:
                return isValidAS(args);


            case Keywords.DS:
                return isValidDS(args);

            case Keywords.GAS:
                return isValidGAS(args);

            case Keywords.USE:
                return isValidUSE(args);

            case Keywords.QUIT:
                return isValidQUIT(args);

            default:
                return false;
        }
        }

    public void printHelp(){
        System.out.println("use");
        System.out.println("\t<commandType> <commandArgs>");
        System.out.println("\nwhere <commandType> is one of:");
        System.out.println("\t 'as'  ----------------- add a student");
        System.out.println("\t 'gas' ----------------- display all students");
        System.out.println("\t 'use' ----------------- update student email");
        System.out.println("\t 'ds'  ----------------- delete a student");
        System.out.println("\t 'quit'  ----------------- quit the program");
        System.out.println("\nAnd where <commandArgs> is one of:");
        System.out.println("\t for 'as':  <first name> <last name> <email> <enrollment date in format yyyy-[m]m-[d]d>");
        System.out.println("\t for 'gas' or 'quit':  ");
        System.out.println("\t for 'use': <student id> <new email>");
        System.out.println("\t for 'ds':  <student id");
    }

    private boolean isValidAS(String[] args){
        if (args.length != 5){
            return false;
        }
        return isName(args[1]) && isName(args[2]) && isEmail(args[3]) && isDate(args[4]);
    }

    private boolean isValidGAS(String[] args){
        if (args.length != 1){
            return false;
        }
        return true;
    }

    private boolean isValidQUIT(String[] args){
        if (args.length != 1){
            return false;
        }
        return true;
    }


    private boolean isValidUSE(String[] args){
        if (args.length != 3){
            return false;
        }
        return isStudentId(args[1]) && isEmail(args[2]);
    }

    private boolean isValidDS(String[] args){
        if (args.length != 2){
            return false;
        }
        return isStudentId(args[1]);
    }

    private boolean isEmail(String s){
        return true;
    }

    private boolean isStudentId(String s){
        try {
            Integer.parseUnsignedInt(s);
        }
        catch (NumberFormatException e){
            return false;
        }
        return true;
    }

    /**
     *
     * @return
     */
    private boolean isDate(String s){
        try{
            Date.valueOf(s);
        } catch (IllegalArgumentException e) {
            return false;
        }
        return true;
    }

    //names must only contain letters or hyphens
    private boolean isName(String s){
        return true;
    }

}
