package pl.coderslab.homeworks.multiarrays;


public class Main02 {

    public static void main(String[] args) {
        int[][] arr = {{1, 2, 3}, {4, 5, 6}
        };
        int[] minima = minimum(arr);

        System.out.println("Minima jsou: ");
        for (int min : minima) {
            System.out.println(min);
        }
    }
        public static int[] minimum(int[][] arr)   {
          int[] result = new int[arr.length];

          for (int i = 0; i < arr.length; i++) {
              result[i] = arr[i][0];
              for (int j = 1; j < arr[i].length; j++) {
                  if (arr[i][j] < result[i]) {
                      result[i] = arr[i][j];
                  }
              }
          }
          return result;
        }
    }


