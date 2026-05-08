package Assignments;

public class HollowDiamond {
    static void main(String[] args) {
        for (int i = 1; i <= 4; i++) {
            for (int j = 4; j > i; j--) {
                System.out.print(" ");
            }

            int k = 1;
            do {
                if (k == 1 || k == (2 * i - 1)) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
                k++;
            } while (k <= (2 * i - 1));
            System.out.println();
        }

        for (int i = 3; i >= 1; i--) {
            for (int j = 1; j <= (4 - i); j++) {
                System.out.print(" ");
            }

            int k = 1;
            do {
                if (k == 1 || k == (2 * i - 1)) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
                k++;
            } while (k <= (2 * i - 1));
            System.out.println();
        }
    }
}
