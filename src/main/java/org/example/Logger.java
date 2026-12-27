package org.example;
import java.util.ArrayList;

public class Logger {

    private static Logger instance;
    private ArrayList<String> logs = new ArrayList<>();

    private Logger() {
    }

    public static Logger getInstance() {
        if (instance == null) {
            instance = new Logger();
        }
        return instance;
    }

    public void log(String message) {
        logs.add(message);
        System.out.println(message);
    }

    public void showLogs() {
        System.out.println("Історія логування:");

        for (String message : logs) {
            System.out.println(message);
        }
    }
}
