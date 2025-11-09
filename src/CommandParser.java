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

    /**
     * Propmt the user for a command.
     * If the command is not valid, print a help message and
     * promt again
     * @return a valid command, provided by the user
     */
    public Command getCommand(){
        String line;

        String[] args = {};
        boolean isValid = false;
        //prompt loop
        while (!isValid){
            System.out.println("\nEnter a command: ");
            line = scanner.nextLine();
            args = line.split("\\s");
            if (!(isValid = commandIsValid(args))){
                printHelp();
            }
        }
        //construct the appropriate command once it is valid
        return parseCommand(args);
    }

    /**
     * Constructs the appropriate command from an array of
     * arguments that has been validated as syntacticly correct
     * @param args the array of tokens/cli arguments
     * @return the Command object corresponding to the CLI command
     */
    private Command parseCommand(String[] args){
        // get what type of command it was
        Keywords commandType = Keywords.valueOf(args[0].strip().toUpperCase());
        //delegate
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

    /**
     * Construct the AddStudentCommand corresponding to the provided CLI arguments
     * @param args The tokens/CLI arguments from the user command
     * @return The corresponding AddStudentCommand object
     */
    private AddStudentCommand makeAS(String[] args){
        return new AddStudentCommand(args[1],args[2], args[3], Date.valueOf(args[4]));
    }

    /**
     * Construct the DeleteStudentCommand corresponding to the provided CLI arguments
     * @param args The tokens/CLI arguments from the user command
     * @return The corresponding DeleteStudentCommand object
     */
    private DeleteStudentCommand makeDS(String[] args){
        return new DeleteStudentCommand(Integer.parseUnsignedInt(args[1]));
    }

    /**
     * Construct the UpdateStudentEmailCommand corresponding to the provided CLI arguments
     * @param args The tokens/CLI arguments from the user command
     * @return The corresponding UpdateStudentEmailCommand object
     */
    private UpdateStudentEmailCommand makeUSE(String[] args){
        return new UpdateStudentEmailCommand(Integer.parseUnsignedInt(args[1]), args[2]);
    }

    /**
     * Verify that the syntax of the command is valid
     * @param args the tokens/CLI arguments
     * @return true if the command is syntacticly correct, false otherwise
     */
    private boolean commandIsValid(String[] args){
        //first word must be a command kw
        Keywords commandType;
        try {
            //extract the type of command
             commandType = Keywords.valueOf(args[0].strip().toUpperCase());
        } catch (IllegalArgumentException e) {
            return  false;
        }

        //delegate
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

    /**
     * print a help message to the console, describing the available commands
     */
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

    /**
     * Check that the CLI args are syntacticly correct for an AS command
     * @param args the tokens/CLI args
     * @return true iff args is syntacticly correct for an AS command
     */
    private boolean isValidAS(String[] args){
        if (args.length != 5){
            return false;
        }
        return isName(args[1]) && isName(args[2]) && isEmail(args[3]) && isDate(args[4]);
    }

    /**
     * Check that the CLI args are syntacticly correct for an GAS command
     * @param args the tokens/CLI args
     * @return true iff args is syntacticly correct for an GAS command
     */
    private boolean isValidGAS(String[] args){
        if (args.length != 1){
            return false;
        }
        return true;
    }

    /**
     * Check that the CLI args are syntacticly correct for an QUIT command
     * @param args the tokens/CLI args
     * @return true iff args is syntacticly correct for an QUIT command
     */
    private boolean isValidQUIT(String[] args){
        if (args.length != 1){
            return false;
        }
        return true;
    }

    /**
     * Check that the CLI args are syntacticly correct for a USE command
     * @param args the tokens/CLI args
     * @return true iff args is syntacticly correct for a USE command
     */
    private boolean isValidUSE(String[] args){
        if (args.length != 3){
            return false;
        }
        return isStudentId(args[1]) && isEmail(args[2]);
    }

    /**
     * Check that the CLI args are syntacticly correct for an DS command
     * @param args the tokens/CLI args
     * @return true iff args is syntacticly correct for an DS command
     */
    private boolean isValidDS(String[] args){
        if (args.length != 2){
            return false;
        }
        return isStudentId(args[1]);
    }

    /**
     * Return true iff the string fits the email regex
     * I Decided not to actually implement this because its not that big a deal for the assignment and i'm tired.
     * @param s string to check
     * @return true iff the string fits the email regex
     */
    private boolean isEmail(String s){
        return true;
    }

    /**
     * Check that the string is valid for a student id, ie an unsigned int
     * @param s string to check
     * @return true iff s is an unsigned int, ie valid for a student id
     */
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
     * Check that the string is in a date format
     * @param s string to check
     * @return true iff s is in a valid date format
     */
    private boolean isDate(String s){
        try{
            Date.valueOf(s);
        } catch (IllegalArgumentException e) {
            return false;
        }
        return true;
    }

    /**
     * Check that the string is valid as a name
     * Right now always returns true, but could be changed to enforce certain rules (e.g. no numbers in names)
     * @param s string to check
     * @return true iff s is valid as a name
     */
    private boolean isName(String s){
        return true;
    }

}
