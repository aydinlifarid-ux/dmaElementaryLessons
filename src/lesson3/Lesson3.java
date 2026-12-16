package lesson3;

import utils.CustomUtils;

public class Lesson3 {

    public static void arr() {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        System.out.println(CustomUtils.toString(arr));
    }

    public static void arrTotal() {
        System.out.println("Enter length of array : ");
        double total = 0;
        int[] arr = new int[CustomUtils.inputNumInt()];
        for (int i = 0; i < arr.length; i++) {
            System.out.println("Enter number : ");
            arr[i] = CustomUtils.inputNumInt();
            total += arr[i];
        }
        System.out.println(total / arr.length);
    }

    public static void arrEvenOrOdd() {
        System.out.println("Enter length of array : ");
        int[] arr = new int[CustomUtils.inputNumInt()];
        for (int i = 0; i < arr.length; i++) {
            System.out.println("Enter number : ");
            arr[i] = CustomUtils.inputNumInt();
        }
        int evenCount = 0;
        int evenTotal = 0;
        int oddCount = 0;
        int oddTotal = 0;
        for (int k = 0; k < arr.length; k++) {
            if (arr[k] % 2 == 0) {
                evenCount++;
                evenTotal += arr[k];
            }
            if (arr[k] % 2 == 1) {
                oddCount++;
                oddTotal += arr[k];
            }
        }
        System.out.println("Even numbers : " + evenCount);
        System.out.println("Even Total : " + evenTotal);
        System.out.println("Odd numbers : " + oddCount);
        System.out.println("Odd Total : " + oddTotal);
    }

    public static void minMaxArr() {
        System.out.println("Enter length of array : ");
        int min = 0;
        int max = 0;
        int[] arr = new int[CustomUtils.inputNumInt()];
        for (int i = 0; i < arr.length; i++) {
            System.out.println("Enter number : ");
            arr[i] = CustomUtils.inputNumInt();
            if (i == 0) {
                min = arr[i];
                max = arr[i];
            }
            if (arr[i] < min) {
                min = arr[i];
            }
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        System.out.println("Smallest number : " + min);
        System.out.println("Largest number : " + max);
    }

    public static void printBackwards() {
        System.out.println("Enter length of array : ");
        int[] arr = new int[CustomUtils.inputNumInt()];
        for (int i = 0; i < arr.length; i++) {
            System.out.println("Enter number : ");
            arr[i] = CustomUtils.inputNumInt();
        }
        int[] backwards = new int[arr.length];
        for (int i = arr.length - 1; i >= 0; i--) {
            backwards[arr.length - 1 - i] = arr[i];
        }
        System.out.print(CustomUtils.toString(backwards));
    }

    public static void ifArr() {
        System.out.println("Enter length of array : ");
        int[] arr = new int[CustomUtils.inputNumInt()];
        for (int i = 0; i < arr.length; i++) {
            System.out.println("Enter number : ");
            arr[i] = CustomUtils.inputNumInt();
        }
        System.out.println("Enter random number : ");
        int randomNumber = CustomUtils.inputNumInt();
        int foundIndex = -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == randomNumber) {
                foundIndex = i;
            }
        }
        if (foundIndex == -1) {
            System.out.println("No such number in the array");
        } else {
            System.out.println("The number in the array found : " + randomNumber + " equals to index of " + foundIndex);
        }
    }
}
