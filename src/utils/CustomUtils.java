package utils;

import java.util.Scanner;

public class CustomUtils {
    public static final Scanner scanner = new Scanner(System.in);

    public static String inputText() {
        return scanner.nextLine();
    }

    public static double inputNumDouble() {
        while (!scanner.hasNextDouble()) {
            System.out.println("Wrong input!\nTry again : ");
            scanner.next();
        }
        return scanner.nextDouble();
    }

    public static int inputNumInt() {
        while (!scanner.hasNextInt()) {
            System.out.println("Wrong input!\nTry again : ");
            scanner.next();
        }
        return scanner.nextInt();
    }

    public static char inputChar() {
        return scanner.next().charAt(0);
    }
}