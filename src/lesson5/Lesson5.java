package lesson5;

import utils.CustomUtils;

public class Lesson5 {
    public static int sum(int a, int b) {
        return a + b;
    }

    public static boolean checkEven(int a) {
        if (a % 2 == 0) {
            return true;
        } else {
            return false;
        }
    }

    public static int getMaxNumber(int a, int b, int c) {
        if (a > b && a > c) {
            return a;
        } else if (b > a && b > c) {
            return b;
        } else {
            return c;
        }
    }

    public static String toUpperCase(String str) {
        return str.toUpperCase();
    }

    public static int findSymbols(String text, char s) {
        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == s) {
                count++;
            }
        }
        return count;
    }

    public static String joinText(String text1, String text2) {
        return text1 + " " + text2;
    }
}
