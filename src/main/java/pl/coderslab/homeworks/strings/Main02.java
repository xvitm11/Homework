package pl.coderslab.homeworks.strings;


public class Main02 {

    public static void main(String[] args) {

            String text = "Kuzle a muzle";
            char forReplace = 'z';
            char replacement = 'B';
        StringBuilder sb = new StringBuilder();
        char ch = 'A';
        sb.append(ch); // sb teď obsahuje "A"
        sb.append('B'); // sb teď obsahuje "AB"
        System.out.println(sb.toString()); // vypíše: AB

    }

}
