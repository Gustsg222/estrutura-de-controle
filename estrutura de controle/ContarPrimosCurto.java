import java.util.Scanner;

public class ContarPrimosCurto {

    
    static boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int count = 0;

        System.out.println("--- Digite 10 Números ---");

        for (int i = 0; i < 10; i++) {
            System.out.print("Num " + (i + 1) + ": ");
            int num = s.nextInt();
            
            if (isPrime(num)) {
                count++;
            }
        }

        System.out.println("\n--- Resultado ---");
        System.out.println("Primos digitados: " + count);

        s.close();
    }
}