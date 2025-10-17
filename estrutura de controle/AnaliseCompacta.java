import java.util.Scanner;

public class AnaliseCompacta {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        final int N = 5;
        
        int c50 = 0; // Contador idade > 50
        double sAlt = 0.0; // Soma altura 10-20
        int c1020 = 0; // Contador idade 10-20
        int cPeso40 = 0; // Contador peso < 40

        System.out.println("--- Dados de 5 Pessoas ---");

        for (int i = 1; i <= N; i++) {
            System.out.printf("Pessoa %d (Idade, Altura(m), Peso(kg)):%n", i);
            int idade = s.nextInt();
            double altura = s.nextDouble();
            double peso = s.nextDouble();

            if (idade > 50) c50++;
            
            if (idade >= 10 && idade <= 20) {
                sAlt += altura;
                c1020++;
            }
            
            if (peso < 40) cPeso40++;
        }

       
        double mediaAlt = (c1020 > 0) ? sAlt / c1020 : 0.0;
        double porcPeso40 = (double) cPeso40 / N * 100;

       
        System.out.println("\n" + "=".repeat(30));
        System.out.println("RESULTADOS");
        System.out.println("=".repeat(30));
        System.out.println("1. > 50 anos: " + c50);
        System.out.printf("2. Média Altura (10-20): %.2f m%n", mediaAlt);
        System.out.printf("3. %% Peso < 40 kg: %.2f%%%n", porcPeso40);
        System.out.println("=".repeat(30));

        s.close();
    }
}