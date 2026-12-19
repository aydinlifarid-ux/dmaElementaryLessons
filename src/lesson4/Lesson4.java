package lesson4;

import utils.CustomUtils;

import java.util.Arrays;

public class Lesson4 {

    public static void ascendingArr() {
        System.out.println("Enter the length of the array : ");
        int[] arr = new int[CustomUtils.inputNumInt()];
        for (int i = 0; i < arr.length; i++) {
            System.out.println("Enter numbers : ");
            arr[i] = CustomUtils.inputNumInt();
        }
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] > arr[j]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        System.out.println("Ascending list is : " + CustomUtils.toString(arr));
    }

    public static void descendingArr() {
        System.out.println("Enter the length of the array : ");
        int[] arr = new int[CustomUtils.inputNumInt()];
        for (int i = 0; i < arr.length; i++) {
            System.out.println("Enter numbers : ");
            arr[i] = CustomUtils.inputNumInt();
        }
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] < arr[j]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        System.out.println("Descending list is : " + CustomUtils.toString(arr));
    }

    public static void swapArr() {
        System.out.println("Enter the length of the array : ");
        int[] arr = new int[CustomUtils.inputNumInt()];
        for (int i = 0; i < arr.length; i++) {
            System.out.println("Enter numbers : ");
            arr[i] = CustomUtils.inputNumInt();
        }
        int temp = arr[0];
        arr[0] = arr[arr.length - 1];
        arr[arr.length - 1] = temp;
        System.out.println("Swapped list is : " + CustomUtils.toString(arr));
    }

    public static void evenArr() {
        System.out.println("Enter the length of the array : ");
        int[] arr = new int[CustomUtils.inputNumInt()];
        for (int i = 0; i < arr.length; i++) {
            System.out.println("Enter numbers : ");
            arr[i] = CustomUtils.inputNumInt();
        }
        int[] temp = new int[arr.length];
        int index = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                temp[index] = arr[i];
                index++;
            }
        }
        int[] evenArr = new int[index];
        for (int i = 0; i < index; i++) {
            evenArr[i] = temp[i];
        }
        System.out.println("Even list is : " + CustomUtils.toString(evenArr));
    }

    public static void secondMaxArr() {
        System.out.println("Enter the length of the array : ");
        int[] arr = new int[CustomUtils.inputNumInt()];
        for (int i = 0; i < arr.length; i++) {
            System.out.println("Enter numbers : ");
            arr[i] = CustomUtils.inputNumInt();
        }
        int min = arr[0];
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        int secondMax = min;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > secondMax && arr[i] < max) {
                secondMax = arr[i];
            }
        }
        System.out.println("Second max number is : " + secondMax);
    }

    public static void removeDuplicates() {
        System.out.println("Enter the length of the array : ");
        int[] arr = new int[CustomUtils.inputNumInt()];
        for (int i = 0; i < arr.length; i++) {
            System.out.println("Enter numbers : ");
            arr[i] = CustomUtils.inputNumInt();
        }
        int[] temp = new int[arr.length];
        int index = 0;
        for (int i = 0; i < arr.length; i++) {
            int j;
            for (j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    break;
                }
            }
            if (j == arr.length) {
                temp[index] = arr[i];
                index++;
            }
        }
        int[] result = new int[index];
        for (int i = 0; i < index; i++) {
            result[i] = temp[i];
        }
        System.out.println("Removed duplicate list : " + CustomUtils.toString(result));
    }


}
