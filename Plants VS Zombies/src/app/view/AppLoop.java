package app.view;

import app.enums.Menu;

import java.util.Scanner;

public class AppLoop {
    private static final Scanner scanner= new Scanner(System.in);
    private static boolean isRunning = true;
    public static void run()
    {
        while (isRunning)
        {
            // >>> main App loop here
        }
    }

    public static void setIsRunning(boolean isRunning) {
        AppLoop.isRunning = isRunning;
    }
}
