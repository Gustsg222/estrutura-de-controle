
import java.util.Scanner;

public class MediaMinima {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        double soma = 0;
        int count = 0;
        int idade;

        System.out.println("Idades (0 p/ finalizar):");

        // Loop principal
        while ((idade = s.nextInt()) != 0) {
            if (idade > 0) {
                soma += idade;
                count++;
            }
        }
        s.close();

       
        System.out.println("\n--- Média ---");
        if (count > 0) {
            System.out.printf("Média: %.2f%n", soma / count);
        } else {
            System.out.println("Nenhuma idade válida.");
        }
    }
}