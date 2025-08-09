package pl.coderslab.homeworks.multiarrays;

public class Main01 {

    public static void main(String[] args) {
        // Příkladové dvourozměrné pole
        int[][] task1Array = {
                {1,  2,  3,  4},
                {5,  6,  7,  8},
                {9, 10, 11, 12}
        };

        // 1) prvek ve 3. sloupci a 2. řádku
        int thirdColSecondRow = task1Array[1][2];

        // 2) délka pole ve 2. řádku
        int secondRowLength = task1Array[1].length;

        // 3) prvek ve 4. sloupci a 3. řádku
        int fourthColThirdRow = task1Array[2][3];

        // Výpis výsledků
        System.out.println("Prvek (2. řádek, 3. sloupec): " + thirdColSecondRow);
        System.out.println("Délka 2. řádku: " + secondRowLength);
        System.out.println("Prvek (3. řádek, 4. sloupec): " + fourthColThirdRow);
    }
}
