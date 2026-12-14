package lesson2;

public class Lesson2 {

    public static void printNumber() {
        for (int i = 1; i <= 20; i++) {
            System.out.println(i);
        }
    }

    public static void evenNumberSum() {
        int result = 0;
        for (int i = 1; i <= 100; i++) {
            if (i % 2 == 0) {
                result += i;
            }
        }
        System.out.println(result);
    }

    public static void oddNumberProduct() {
        double result = 1;
        for (int i = 1; i <= 100; i++) {
            if (i % 2 == 1) {
                result *= i;
            }
        }
        System.out.println(result);
    }

    public static void decrementNumber() {
        for (int i = 10; i >= 1; i--) {
            System.out.println(i);
        }
    }

    public static void mathPower() {
        int result = 0;
        for (int i = 1; i <= 100; i++) {
            result += i * i;
        }
        System.out.println(result);
    }

    public static int factorial(int number) {
        int result = 1;
        for (int i = 1; i <= number; i++) {
            result *= i;
        }
        return result;
    }
}