package Common;

import java.awt.*;

public class Constants {
    public static Color backgroundColor = new Color(0xFF0d1321);
    public static Color primaryColor = new Color(0xFF3a31d8);
    public static Color secondaryColor = new Color(0xFF020024);
    public static Color accentColor = new Color(0xFF0600c2);
    public static Color textColor = new Color(0xFFf0ebd8);
    public static Color fadedColor = new Color(217, 217, 217, 14);

    public static boolean isDarkMode = true;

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