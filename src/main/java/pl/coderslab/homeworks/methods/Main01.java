package pl.coderslab.homeworks.methods;


public class Main01 {

    public static void main(String[] args) {
        double age = 16;
        double dogYears = dogAge(age);
        System.out.println("Dog age is: " + dogYears);
    }

    public static double dogAge(double dogAge) {
        if (dogAge <= 2) {
            return dogAge * 10.5;

    }  else{
        return 21 + (dogAge -2) *4;
}
  }
    }


