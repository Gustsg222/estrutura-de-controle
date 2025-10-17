import java.util.Scanner;

public class Analise10Pessoas {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        final int N = 10;
        
        
        double somaIdades = 0;
        int countPesadoBaixo = 0; 

        System.out.println("--- Entrada de Dados para " + N + " Pessoas ---");

        for (int i = 1; i <= N; i++) {
            System.out.printf("\nPessoa %d:%n", i);
            
            try {
             
                System.out.print("  Idade: "); int idade = s.nextInt();
                System.out.print("  Peso (kg): "); double peso = s.nextDouble();
                System.out.print("  Altura (m): "); double altura = s.nextDouble();

               
                somaIdades += idade;

              
                if (peso > 90 && altura < 1.50) {
                    countPesadoBaixo++;
                }

            } catch (java.util.InputMismatchException e) {
                System.out.println("Erro: Entrada inválida. Por favor, digite números.");
                s.nextLine(); 
                i--; 
            }
        }

      
        
       
        double mediaIdades = somaIdades / N;

       
        
       
        System.out.println("\n" + "=".repeat(40));
        System.out.println("RESULTADOS DA ANÁLISE");
        System.out.println("=".repeat(40));
        
        System.out.printf("1. Média das idades: %.2f anos%n", mediaIdades);
        System.out.println("2. Pessoas com Peso > 90 kg e Altura < 1,50 m: " + countPesadoBaixo);
        System.out.println("=".repeat(40));

        s.close();
    }
}