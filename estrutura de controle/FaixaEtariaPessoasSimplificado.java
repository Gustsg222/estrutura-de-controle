import java.util.Scanner;
import java.text.DecimalFormat;

public class FaixaEtariaPessoasSimplificado {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final int NUM_PESSOAS = 8;
        
        
        int[] contagens = new int[5]; 
        
        System.out.println("--- Classificação de Idades (" + NUM_PESSOAS + " Pessoas) ---");

       
        for (int i = 1; i <= NUM_PESSOAS; i++) {
            int idade = lerIdade(scanner, i);

           
            if      (idade <= 15) contagens[0]++; 
            else if (idade <= 30) contagens[1]++; 
            else if (idade <= 45) contagens[2]++; 
            else if (idade <= 60) contagens[3]++; 
            else                  contagens[4]++; // Idade > 60
        }

        scanner.close();

      
        DecimalFormat df = new DecimalFormat("0.00");

       
        System.out.println("\n--- Quantidade de Pessoas por Faixa Etária ---");
        System.out.println("1ª (Até 15 anos): " + contagens[0]);
        System.out.println("2ª (16 a 30 anos): " + contagens[1]);
        System.out.println("3ª (31 a 45 anos): " + contagens[2]);
        System.out.println("4ª (46 a 60 anos): " + contagens[3]);
        System.out.println("5ª (Acima de 60 anos): " + contagens[4]);
        
     
        double percPrimeira = (contagens[0] / (double) NUM_PESSOAS) * 100.0;
        double percUltima = (contagens[4] / (double) NUM_PESSOAS) * 100.0;
        
        System.out.println("\n--- Porcentagens ---");
        System.out.println("1ª Faixa Etária (até 15 anos): " + df.format(percPrimeira) + "%");
        System.out.println("5ª Faixa Etária (acima de 60 anos): " + df.format(percUltima) + "%");
    }

    
    public static int lerIdade(Scanner scanner, int indicePessoa) {
        int idade;
        do {
            System.out.print("Digite a idade da Pessoa " + indicePessoa + ": ");
            
            while (!scanner.hasNextInt()) {
                System.out.println("Entrada inválida. Digite um número inteiro para a idade.");
                scanner.next(); 
                System.out.print("Digite a idade da Pessoa " + indicePessoa + ": ");
            }
            idade = scanner.nextInt();

            if (idade < 0) {
                System.out.println("Idade não pode ser negativa.");
            }
        } while (idade < 0);
        return idade;
    }
}