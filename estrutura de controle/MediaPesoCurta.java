import java.util.Scanner;

public class MediaPesoCurta {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        final int N = 15;

        
        double[] somasPeso = new double[4]; 
        int[] contadores = new int[4];

        System.out.println("--- Dados de 15 Pessoas ---");

        for (int i = 0; i < N; i++) {
            System.out.printf("Pessoa %d - Idade e Peso (kg):%n", i + 1);
            int idade = s.nextInt();
            double peso = s.nextDouble();

            int indice = -1;
            if (idade >= 1 && idade <= 10) indice = 0;
            else if (idade >= 11 && idade <= 20) indice = 1;
            else if (idade >= 21 && idade <= 30) indice = 2;
            else if (idade >= 31) indice = 3;

            if (indice != -1) {
                somasPeso[indice] += peso;
                contadores[indice]++;
            }
        }
        s.close();

        System.out.println("\n--- MÉDIAS DE PESO ---");
        
        String[] faixas = {"1 a 10 anos", "11 a 20 anos", "21 a 30 anos", "Acima de 31 anos"};
        
        for (int i = 0; i < 4; i++) {
            double media = contadores[i] > 0 ? somasPeso[i] / contadores[i] : 0.0;
            System.out.printf("%s: %.2f kg (%d pessoas)%n", faixas[i], media, contadores[i]);
        }
    }
}