import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;

public class DBController {

    private Connection con;

    public DBController(){
        String[] envVars = getEnvVars();
        connect(envVars[0], envVars[1], envVars[2]);
    }

    /**
     * Connect to the specified db with specified credentials.
     * @param url the url to the postgres db. must have the dbname at the end
     * @param user the user with which to connect to postgres
     * @param pw the password for the user
     */
    private void connect(String url,String user, String pw) {
        try {
            con = DriverManager.getConnection(url, user, pw);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * reads each line of .env as a parameter of the connection
     * The parameters in .env should be in order:
     *  url
     *  user
     *  password
     * @return an array of the connection paramaters: [url, user, password]
     */
    private String[] getEnvVars(){
        File dotEnv = new File(".env");
        String[] envVars = new String[3];
        try (Scanner s = new Scanner(dotEnv)){
            for (int i = 0; i< 3; i++){
                envVars[i] = s.nextLine();
            }
        }
        catch (FileNotFoundException e){
            throw new RuntimeException(e);
        }
        return envVars;
    }
}
