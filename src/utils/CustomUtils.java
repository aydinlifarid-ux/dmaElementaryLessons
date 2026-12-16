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

    public static String toString(String[] arr) {
        String str = "(";
        for (int i = 0; i < arr.length; i++) {
            str += arr[i];
            if (i < arr.length - 1) {
                str += ",";
            }
        }
        return str + ")";
    }

    public static String toString(int[] arr) {
        String str = "(";
        for (int i = 0; i < arr.length; i++) {
            str += arr[i];
            if (i < arr.length - 1) {
                str += ",";
            }
        }
        return str + ")";
    }
}