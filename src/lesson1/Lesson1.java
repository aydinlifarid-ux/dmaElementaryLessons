package lesson1;

import utils.CustomUtils;

public class Lesson1 {
    public static void mathOp() {
        System.out.println("Enter first number : ");
        double a = CustomUtils.inputNumDouble();
        System.out.println("Select your operation :   + - * /  ");
        char op = CustomUtils.inputChar();
        System.out.println("Enter second number : ");
        double b = CustomUtils.inputNumDouble();

        if (op == '/' && b == 0) {
            System.out.println("Can't divide by zero\nTry again : ");
            mathOp();
        } else {
            switch (op) {
                case '+' -> System.out.println(" Result is : " + (a + b));
                case '-' -> System.out.println(" Result is : " + (a - b));
                case '*' -> System.out.println(" Result is : " + (a * b));
                case '/' -> System.out.println(" Result is : " + (a / b));
                default -> {
                    System.out.println("Invalid operator!\nTry again : ");
                    mathOp();
                }
            }
        }
    }

    public static String getCountOfDays(int days) {
        return switch (days) {
            case 1, 3, 5, 7, 8, 10, 12 -> "has 31 days";
            case 2 -> "has 28 days";
            case 4, 6, 9, 11 -> "has 30 days";
            default -> "No such month to show days!";
        };
    }

    public static String getMonthName(int month) {
        return switch (month) {
            case 1 -> "January";
            case 2 -> "February";
            case 3 -> "March";
            case 4 -> "April";
            case 5 -> "May";
            case 6 -> "June";
            case 7 -> "July";
            case 8 -> "August";
            case 9 -> "September";
            case 10 -> "October";
            case 11 -> "November";
            case 12 -> "December";
            default -> "No such month to show!";
        };
    }

    public static String getSeasonName(int month) {
        return switch (month) {
            case 1, 2, 12 -> "- winter";
            case 3, 4, 5 -> "- spring";
            case 6, 7, 8 -> "- summer";
            case 9, 10, 11 -> "- fall";
            default -> "No such month to show season!";
        };
    }

    public static String getVowels(char ch) {
        return switch (Character.toLowerCase(ch)) {
            case 'a', 'ı', 'o', 'u' -> "qalın sait";
            case 'e', 'ə', 'i', 'ö', 'ü' -> "ince sait";
            default -> "No vowels found!";
        };
    }
}