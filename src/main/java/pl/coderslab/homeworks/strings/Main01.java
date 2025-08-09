package pl.coderslab.homeworks.strings;


public class Main01 {

    public static void main(String[] args) {
     String text = "Kuzle a muzle";
     char forReplace = 'z';
     char replacement = 'B';

     String encrypted = replaceChar(text, forReplace, replacement);

        System.out.println( "Zasifrovany text: " + encrypted);
    }
    public static String replaceChar(String str, char forReplace, char replacement) {
        if (str == null) {
            return null;
        }
        return str.replace(forReplace, replacement);
    }
}
