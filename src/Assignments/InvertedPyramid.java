package Assignments;

public class InvertedPyramid {
    public static void main(String[] args) {

        for (int i = 3; i >= 1; i--) {

            for (int j = 3; j > i; j--) {
                System.out.print(" ");
            }

            int k = 1;
            do {
                System.out.print("*");
                k++;
            } while (k <= (2 * i - 1));

            System.out.println();
        }
    }
}
