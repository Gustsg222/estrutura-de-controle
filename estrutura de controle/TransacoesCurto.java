import java.util.Scanner;
import java.text.DecimalFormat;

public class TransacoesCurto {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final int N = 15;
        double totalVista = 0.0, totalPrazo = 0.0;
        DecimalFormat df = new DecimalFormat("0.00");

        System.out.println("--- 15 Transações (V=Vista, P=Prazo) ---");

        for (int i = 1; i <= N; i++) {
            System.out.print("T" + i + " (V/P): ");
            String codigo = scanner.next().trim().toUpperCase();

            
            if (!codigo.equals("V") && !codigo.equals("P")) {
                System.out.println("Código inválido! Assumindo 'P'.");
                codigo = "P";
            }

            System.out.print("Valor R$: ");
            double valor = scanner.nextDouble(); 

            if (codigo.equals("V")) {
                totalVista += valor;
            } else {
                totalPrazo += valor;
            }
        }
        
        scanner.close();

        double totalGeral = totalVista + totalPrazo;
        double primeiraPrestacao = totalPrazo / 3.0;

        System.out.println("\n====================================");
        System.out.println("--- Resumo ---");
        System.out.println("Total à vista:        R$ " + df.format(totalVista));
        System.out.println("Total a prazo:        R$ " + df.format(totalPrazo));
        System.out.println("Total geral:          R$ " + df.format(totalGeral));
        System.out.println("1ª prestação (3x):    R$ " + df.format(primeiraPrestacao));
        System.out.println("====================================");
    }
}