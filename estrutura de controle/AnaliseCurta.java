import java.util.Scanner;

public class AnaliseCurta {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        final int N = 15;

        double somaIdadeOtimo = 0.0;
        int countOtimo = 0;
        int countRegular = 0;
        int countBom = 0;

        System.out.println("--- Pesquisa de 15 Espectadores (3=Otimo, 2=Bom, 1=Regular) ---");

        for (int i = 0; i < N; i++) {
            System.out.printf("Pessoa %d - Idade e Opinião: ", i + 1);
            int idade = s.nextInt();
            int opiniao = s.nextInt();

            switch (opiniao) {
                case 3: 
                    somaIdadeOtimo += idade;
                    countOtimo++;
                    break;
                case 2: 
                    countBom++;
                    break;
                case 1: 
                    countRegular++;
                    break;
            }
        }
        s.close();

        double mediaIdadeOtimo = (countOtimo > 0) ? somaIdadeOtimo / countOtimo : 0.0;
        double porcentagemBom = (double) countBom / N * 100;

        
        System.out.println("\n--- RESULTADOS ---");
        System.out.printf("1. Média Idades (Ótimo): %.2f anos%n", mediaIdadeOtimo);
        System.out.println("2. Quantidade (Regular): " + countRegular);
        System.out.printf("3. Porcentagem (Bom): %.2f%%%n", porcentagemBom);
    }
}