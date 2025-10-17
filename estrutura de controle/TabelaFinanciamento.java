
import java.util.Scanner;

public class TabelaFinanciamento {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

     
        int[] parcelas = {6, 12, 18, 24, 30, 36, 42, 48, 54, 60};
        double[] acrescimos = {0.03, 0.06, 0.09, 0.12, 0.15, 0.18, 0.21, 0.24, 0.27, 0.30};
        
        System.out.print("Digite o valor original do carro (R$): ");
        double valorOriginal = s.nextDouble();
        s.close();

        System.out.println("\n" + "=".repeat(60));
        System.out.println("TABELA DE PREÇOS E CONDIÇÕES");
        System.out.println("=".repeat(60));
        
      
        double precoVista = valorOriginal * 0.80;
        System.out.printf("| À VISTA (20%% DESC.) | R$ %10.2f | 1x | R$ %10.2f |%n", 
                          precoVista, precoVista);
        System.out.println("-".repeat(60));

       
        System.out.println("| PARCELAS | ACORTE (%) | PREÇO FINAL (R$) | VALOR PARCELA (R$) |");
        System.out.println("-".repeat(60));
        
        for (int i = 0; i < parcelas.length; i++) {
            double acrecimo = acrescimos[i];
            double precoFinal = valorOriginal * (1 + acrecimo);
            double valorParcela = precoFinal / parcelas[i];
            
            System.out.printf("| %8d | %8.0f | R$ %14.2f | R$ %15.2f |%n", 
                              parcelas[i], acrecimo * 100, precoFinal, valorParcela);
        }
        
        System.out.println("=".repeat(60));
    }
}