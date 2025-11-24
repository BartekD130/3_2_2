import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Podaj długość boku (>1): ");
        int n = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Podaj znak do rysowania: ");
        char z = scanner.next().charAt(0);

        System.out.println("\n PEŁNY KWADRAT ");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(z + " ");
            }
            System.out.println();
        }

        System.out.println("\n PUSTY KWADRAT ");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == 0 || i == n - 1 || j == 0 || j == n - 1)
                    System.out.print(z + " ");
                else
                    System.out.print("  ");
            }
            System.out.println();
        }

        System.out.println("\n TRÓJKĄT PEŁNY ");
        for (int i = 1; i <= n; i++) {

            for (int s = 0; s < n - i; s++) {
                System.out.print("  ");
            }

            for (int j = 1; j <= i; j++) {
                System.out.print(z + " ");
            }

            System.out.println();
        }

        System.out.println("\n TRÓJKĄT PUSTY ");
        for (int i = 1; i <= n; i++) {

            for (int s = 0; s < n - i; s++) {
                System.out.print("  ");
            }

            for (int j = 1; j <= i; j++) {

                if (i == 1 || i == n) {
                    System.out.print(z + " ");
                } else if (j == 1 || j == i) {
                    System.out.print(z + " ");
                } else {
                    System.out.print("  ");
                }
            }

            System.out.println();
        }
    }
}
