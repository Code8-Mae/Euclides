import java.util.Scanner;

public class Euclides {

    public static int mcd(int a, int b) {
        while (b != 0) {
            int resto = a % b;
            a = b;
            b = resto;
        }
        return Math.abs(a);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Primer número: ");
        int x = sc.nextInt();
        System.out.print("Segundo número: ");
        int y = sc.nextInt();
        System.out.println("El MCD de " + x + " y " + y + " es " + mcd(x, y));
        sc.close();
    }
}