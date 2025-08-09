package pl.coderslab.homeworks.multiarrays;

public class Main03 {

    public static void main(String[] args) {
        int[][] arr = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        int[] result = lessMore(arr);
        System.out.println("Počet menších než průměr: " + result[0]);
        System.out.println("Počet větších než průměr: " + result[1]);
    }

    public static int[] lessMore(int[][] arr) {
        int sum = 0;
        int count = 0;

        // 1. Sečti všechny prvky a spočítej jejich počet
        for (int[] row : arr) {
            for (int num : row) {
                sum += num;
                count++;
            }
        }

        double average = (double) sum / count;
        System.out.println("Průměr: " + average);

        // 2. Počet menších a větších než průměr
        int less = 0;
        int more = 0;

        for (int[] row : arr) {
            for (int num : row) {
                if (num < average) {
                    less++;
                } else if (num > average) {
                    more++;
                }
                // rovné průměru ignorujeme
            }
        }

        return new int[]{less, more};
    }
}




