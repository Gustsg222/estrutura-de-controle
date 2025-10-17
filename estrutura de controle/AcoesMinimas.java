import java.util.Scanner;

public class AcoesMinimas {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        
        double lTotal = 0.0;
        int cLA = 0; 
        int cLB = 0; 
        String tipo;

        System.out.println("Ação(tipo, compra, venda). Digite F p/ sair.");

        while (true) {
            System.out.print("> ");
            tipo = s.next().toUpperCase(); 
            if (tipo.equals("F")) break;

            try {
                double compra = s.nextDouble();
                double venda = s.nextDouble();
                
                double lucro = venda - compra;

                lTotal += lucro;
                
                if (lucro > 1000.00) cLA++;
                else if (lucro < 200.00) cLB++;
                
                System.out.printf("Lucro %s: R$ %.2f%n", tipo, lucro);
            } catch (Exception e) {
                System.out.println("Entrada inválida. Tente novamente.");
                s.nextLine(); 
            }
        }
        s.close();

        System.out.println("\n--- RELATÓRIO ---");
        System.out.println("Lucro > R$1000: " + cLA);
        System.out.println("Lucro < R$200: " + cLB);
        System.out.printf("Lucro Total: R$ %.2f%n", lTotal);
    }
}