package pl.coderslab.homeworks.strings;

public class Main04 {

    public static void main(String[] args) {
        // Testovací příklady
        System.out.println(triple("qazbbbwsx"));    // výstup: 1

    }

    public static int triple(String str) {
        int count = 0;

        // Projít řetězec a zkontrolovat každou trojici znaků
        for (int i = 0; i < str.length() - 2; i++) {
            char c1 = str.charAt(i);
            char c2 = str.charAt(i + 1);
            char c3 = str.charAt(i + 2);

            if (c1 == c2 && c2 == c3) {
                count++;
                // Nepřeskočíme znaky, protože trojice se mohou překrývat
            }
        }

        return count;
    }
}
