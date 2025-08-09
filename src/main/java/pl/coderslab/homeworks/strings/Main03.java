package pl.coderslab.homeworks.strings;


public class Main03 {

    public static void main(String[] args) {
        String text = "Nejlepsi z Coders Lab";
        int index = 3;
        String result = upperCase(text, index);
        System.out.println("Vysledek je: " + result);

    }
    public static String upperCase(String str, int index)
    {
        if(str == null|| index<= 0) {
            return str;

        }
      StringBuilder sb = new StringBuilder();

        for (int i = 0; i < str.length(); i++) {
            char r = str.charAt(i);

            if (i % index == 0) {
                sb.append(Character.toUpperCase(r));
            }
            else {
                sb.append(str.charAt(i));
            }
        }
        return sb.toString();
        }
    }