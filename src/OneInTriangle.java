public class OneInTriangle {
    public static void main(String[] args) {
        for (int i = 1; i <= 3; i++) {

            for (int j = 1; j <= (3 - i); j++) {
                System.out.print(" 0 ");
            }

            int k = 1;
            do {
                System.out.print(" 1 ");
                k++;
            } while (k <= (2 * i - 1));

            for (int j = 1; j <= (3 - i); j++) {
                System.out.print(" 0 ");
            }
            System.out.println();
        }
    }
}
