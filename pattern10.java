public class pattern10 {
    public static void main(String[] args) {
        int n = 4;
        for (int i = 1; i <= n; i++) {

            // print spaces
            for (int space = 1; space <= n - i; space++) {
                System.out.print("  "); // two spaces for better alignment
            }

            // print descending numbers
            for (int j = i; j >= 1; j--) {
                System.out.print(j + " ");
            }


            // print ascending numbers
            for (int j = 2; j <= i; j++) {
                System.out.print(j + " ");
            }

          

            System.out.println();
        }
    }
}
