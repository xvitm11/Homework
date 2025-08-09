package pl.coderslab.homeworks.arrays;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;

public class Main01 {

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 2, 4, 1, 5};

        int[] unique = returnUnique(arr);

        System.out.println("Unikátní hodnoty: " + Arrays.toString(unique));
    }

    public static int[] returnUnique(int[] arr) {
        // Set neumožňuje duplicitní hodnoty, LinkedHashSet navíc zachová pořadí
        Set<Integer> uniqueSet = new LinkedHashSet<>();

        for (int value : arr) {
            uniqueSet.add(value);
        }

        // Převod Setu zpět na pole typu int[]
        int[] result = new int[uniqueSet.size()];
        int index = 0;
        for (int value : uniqueSet) {
            result[index++] = value;
        }

        return result;
    }
}
