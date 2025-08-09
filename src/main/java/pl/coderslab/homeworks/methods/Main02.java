package pl.coderslab.homeworks.methods;


public class Main02 {

    public static void main(String[] args) {
        int a = 46;
        int b = 15;

        boolean result = divisibleBy(a,b);
        System.out.println(result);



    }
     public static boolean divisibleBy(int a, int b) {
       return a % b == 0;

     }
}
