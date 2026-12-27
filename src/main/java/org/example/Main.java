package org.example;

public class Main {

    public static void main(String[] args) {

        Logger logger1 = Logger.getInstance();
        Logger logger2 = Logger.getInstance();

        logger1.log("Програма запущена");
        logger2.log("Користувач увійшов");
        logger1.log("Дані збережено");

        if (logger1 == logger2) {
            System.out.println("Об'єкти однакові");
        } else {
            System.out.println("Об'єкти різні");
        }

        logger2.showLogs();
    }
}