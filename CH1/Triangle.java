import java.util.Scanner;

public class Triangle {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("How big should the base of the triangle be?");
        int base = scanner.nextInt();

        for (int i=0; i < base + 1; i++) {
            String space = " ";
            String display = "X ";
            for (int j = 0; j < base - i; j++) {
                System.out.print(space);
            }
            for (int j = 0; j < i; j++) {
                System.out.print(display);
            }
            System.out.println();
        }
    }
}
