import java.util.Scanner;

public class AnaliseDados6Pessoas {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        final int N = 6;
        
    
        int count50Menos60 = 0;
        double somaIdadeBaixa = 0.0;
        int countBaixa = 0;
        int countOlhosAzuis = 0;
        int countRuivoNaoAzul = 0;

        System.out.println("--- Dados de " + N + " Pessoas ---");
        System.out.println("Cores dos Olhos: A=Azul, P=Preto, V=Verde, C=Castanho");
        System.out.println("Cores dos Cabelos: P=Preto, C=Castanho, L=Loiro, R=Ruivo\n");

        for (int i = 1; i <= N; i++) {
            System.out.printf("Pessoa %d:%n", i);
            
            try {
               
                System.out.print("  Idade: "); int idade = s.nextInt();
                System.out.print("  Peso (kg): "); double peso = s.nextDouble();
                System.out.print("  Altura (m): "); double altura = s.nextDouble();
                System.out.print("  Cor dos Olhos (A, P, V, C): "); String olhos = s.next().toUpperCase();
                System.out.print("  Cor dos Cabelos (P, C, L, R): "); String cabelo = s.next().toUpperCase();

                
                if (idade > 50 && peso < 60) {
                    count50Menos60++;
                }

              
                if (altura < 1.50) {
                    somaIdadeBaixa += idade;
                    countBaixa++;
                }

                if (olhos.equals("A")) {
                    countOlhosAzuis++;
                }
                
                
                if (cabelo.equals("R") && !olhos.equals("A")) {
                    countRuivoNaoAzul++;
                }

            } catch (java.util.InputMismatchException e) {
                System.out.println("Entrada inválida. Tente novamente.");
                s.nextLine(); 
                i--; 
            }
        }

       
        double mediaIdadeBaixa = (countBaixa > 0) ? somaIdadeBaixa / countBaixa : 0.0;

        
        double porcentagemAzul = (double) countOlhosAzuis / N * 100;

        
        System.out.println("\n" + "=".repeat(45));
        System.out.println("RESULTADOS DA ANÁLISE");
        System.out.println("=".repeat(45));
        
        System.out.println("1. Pessoas com idade > 50 e peso < 60 kg: " + count50Menos60);
        
        if (countBaixa > 0) {
            System.out.printf("2. Média das idades (Altura < 1,50 m): %.2f anos%n", mediaIdadeBaixa);
        } else {
            System.out.println("2. Média das idades (Altura < 1,50 m): N/A (Nenhuma pessoa com altura < 1,50 m).");
        }
        
        System.out.printf("3. Porcentagem de pessoas com olhos azuis: %.2f%%%n", porcentagemAzul);
        System.out.println("4. Pessoas ruivas que não têm olhos azuis: " + countRuivoNaoAzul);
        System.out.println("=".repeat(45));

        s.close();
    }
}