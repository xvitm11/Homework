package pl.coderslab.homeworks.arrays;

public class Main03 {

    public static void main(String[] args) {
        int[] sampleArray = {3, 8, 2, 5, 9};
        int element = 77;

        boolean result = contains(sampleArray, element);
        System.out.println("Pole obsahuje prvek " + element + ": " + result);
    }

    public static boolean contains(int[] arr, int element) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == element) {
                return true;
            }
        }
        return false;
    }
}
