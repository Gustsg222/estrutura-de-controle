import java.util.Scanner;

public class TabuadaMinima {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("--- Gerador de Tabuada (1 a 10) ---");
        System.out.print("Digite o número: ");
        
        
        int numero = scanner.nextInt(); 
        scanner.close();

        System.out.println("\n--- Tabuada do " + numero + " ---");

       
        for (int i = 1; i <= 10; i++) {
            
            System.out.println(numero + " x " + i + " = " + (numero * i));
        }
        
        System.out.println("--------------------------");
    }
}