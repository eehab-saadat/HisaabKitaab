package Common;

import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;

public class Constants {
    public static Color backgroundColor = new Color(0xFF0d1321);
    public static Color primaryColor = new Color(0xFF3a31d8);
    public static Color secondaryColor = new Color(0xFF020024);
    public static Color accentColor = new Color(0xFF0600c2);
    public static Color textColor = new Color(0xFFf0ebd8);
    public static Color fadedColor = new Color(217, 217, 217, 14);
    public static Color errorColor = new Color(0xFFff0000);
    public static Color successColor = new Color(0xFF00ff00);

    public static String CASHIER = "cashier";
    public static String MANAGER = "manager";
    public static String DATALOGGER = "datalogger";
    public static String SUPERADMIN = "superadmin";

    public static String DEFAULT_PASSWORD = "Password_123";

    public static String DATABASE_URL = "jdbc:sqlite:src/main/java/Storage/khaata.db";

    public static ArrayList<String> EMPLOYEE_TYPES = new ArrayList<String>(){
        {
            add(CASHIER);
            add(MANAGER);
            add(DATALOGGER);
            add(SUPERADMIN);
        }
    };

    public static HashMap<String, Character> EMPLOYEE_TYPE_CODES = new HashMap<String, Character>(){
        {
            put(CASHIER, 'C');
            put(MANAGER, 'M');
            put(DATALOGGER, 'D');
            put(SUPERADMIN, 'S');
        }
    };
    public static boolean isDarkMode = true;

    public static String getPath(String path){

        String[] arr = path.split("\\.");

        return arr[0]+(isDarkMode?"-dark":"-light")+"."+arr[1];
    }

    public static void toggleColorMode(){
        if(isDarkMode){
            backgroundColor = new Color(0xFFf0ebd8);
            primaryColor = new Color(0xFF2f27ce);
            secondaryColor = new Color(0xFFdddbff);
            accentColor = new Color(0xFF443dff);
            textColor = new Color(0xFF0d1321);
        }else{
            backgroundColor = new Color(0xFF0d1321);
            primaryColor = new Color(0xFF3a31d8);
            secondaryColor = new Color(0xFF020024);
            accentColor = new Color(0xFF0600c2);
            textColor = new Color(0xFFf0ebd8);
        }
        isDarkMode = !isDarkMode;
    }
}