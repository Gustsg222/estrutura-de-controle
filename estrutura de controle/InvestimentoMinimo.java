import java.util.Scanner;

public class InvestimentoMinimo {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        double tI = 0.0; 
        double tJ = 0.0; 
        int cod;

        System.out.println("Cod, Tipo(1-3), Valor. Cod <= 0 p/ sair.");

        while (true) {
            System.out.print("> ");
            cod = s.nextInt();
            if (cod <= 0) break;

            int tipo = s.nextInt();
            double valor = s.nextDouble();

            double taxa = 0.0;

            switch (tipo) {
                case 1: taxa = 0.015; break; 
                case 2: taxa = 0.020; break; 
                case 3: taxa = 0.040; break; 
                default: 
                    System.out.println("Tipo inválido. Ignorado.");
                    continue;
            }

            double juros = valor * taxa;
            tI += valor;
            tJ += juros;

            System.out.printf("Rendimento: R$ %.2f%n", juros);
        }
        s.close();

        System.out.println("\n--- TOTAIS ---");
        System.out.printf("Total Investido: R$ %.2f%n", tI);
        System.out.printf("Total Juros Pagos: R$ %.2f%n", tJ);
    }
}