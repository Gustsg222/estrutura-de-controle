import java.util.Scanner;

public class SomaCurta {

   
    static boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int somaPar = 0;
        int somaPrimo = 0;

        System.out.println("--- Digite 10 Números ---");

        for (int i = 0; i < 10; i++) {
            System.out.print("Num " + (i + 1) + ": ");
            int num = s.nextInt(); 

            if (num % 2 == 0) {
                somaPar += num;
            }

            if (isPrime(num)) {
                somaPrimo += num;
            }
        }

        System.out.println("\n" + "=".repeat(25));
        System.out.println("Soma Pares: " + somaPar);
        System.out.println("Soma Primos: " + somaPrimo);
        System.out.println("=".repeat(25));

        s.close();
    }
}