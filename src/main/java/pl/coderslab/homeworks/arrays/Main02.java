package pl.coderslab.homeworks.arrays;

import java.util.Arrays;


public class Main02 {

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 2, 4, 1, 5};
        int[] result = append(arr);
        System.out.println(Arrays.toString(result)); // [1, 2, 3, 3, 2, 1]
    }

    public static int[] append(int[] arr) {
        int originalLength = arr.length;
        int[] result = new int[originalLength * 2];

        // První polovina – zkopíruj původní prvky
        for (int i = 0; i < originalLength; i++) {
            result[i] = arr[i];
        }

        // Druhá polovina – zkopíruj původní prvky v obráceném pořadí
        for (int i = 0; i < originalLength; i++) {
            result[originalLength + i] = arr[originalLength - 1 - i];
        }

        return result;


    }

}
