public class Lesson1 {
    public static void mathOp() {
        System.out.println("Enter first number : ");
        double a = CustomUtils.inputNumDouble();
        System.out.println("Select your operation :   + - * /  ");
        char op = CustomUtils.inputChar();
        System.out.println("Enter second number : ");
        double b = CustomUtils.inputNumDouble();

        if (op == '/' && (a == 0 || b == 0)) {
            System.out.println("Can't divide by zero\nTry again : ");
            mathOp();
        }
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
        mathOp();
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
            default -> "Wrong input!";
        };
    }

    public static String getSeasonName(int month) {
        return switch (month) {
            case 1, 2, 12 -> "is winter";
            case 3, 4, 5 -> "is spring";
            case 6, 7, 8 -> "is summer";
            case 9, 10, 11 -> "is fall";
            default -> "Wrong input!";
        };
    }

    public static String getVowels(char ch) {
        return switch (ch) {
            case 'a', 'ı', 'o', 'u' -> "qalın sait";
            case 'e', 'ə', 'i', 'ö', 'ü' -> "qalın sait";
            default -> "Wrong input!\nNo vowels found!";
        };
    }
}