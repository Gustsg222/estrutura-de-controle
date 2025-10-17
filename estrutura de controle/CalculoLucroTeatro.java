import java.text.DecimalFormat;

public class CalculoLucroTeatro {

    public static void main(String[] args) {
       
        final double PRECO_BASE = 5.00;
        final int VENDAS_BASE = 120;
        final double DESPESAS_FIXAS = 200.00;
        final double VARIACAO_PRECO = 0.50;
        final int VARIACAO_VENDAS = 26;
        
       
        double lucroMaximo = Double.NEGATIVE_INFINITY; 
        double precoLucroMaximo = 0.0;
        int ingressosLucroMaximo = 0;
        
        
        DecimalFormat df = new DecimalFormat("0.00");
        
        System.out.println("------------------------------------------------------------------");
        System.out.println("| Preço (R$) | Ingressos Vendidos | Receita (R$) | Lucro (R$) |");
        System.out.println("------------------------------------------------------------------");

        
        for (double precoAtual = PRECO_BASE; precoAtual >= 1.00; precoAtual -= VARIACAO_PRECO) {
            
           
            double descontoTotal = PRECO_BASE - precoAtual;
            int numPassos = (int) Math.round(descontoTotal / VARIACAO_PRECO);
            
            
            int ingressosVendidos = VENDAS_BASE + (numPassos * VARIACAO_VENDAS);
            
            
            double receita = precoAtual * ingressosVendidos;
            
            
            double lucro = receita - DESPESAS_FIXAS;
            
           
            System.out.printf("| %10s | %18d | %12s | %10s |\n",
                df.format(precoAtual),
                ingressosVendidos,
                df.format(receita),
                df.format(lucro)
            );
            
            
            if (lucro > lucroMaximo) {
                lucroMaximo = lucro;
                precoLucroMaximo = precoAtual;
                ingressosLucroMaximo = ingressosVendidos;
            }
        }
        
        System.out.println("------------------------------------------------------------------");
        
        
        System.out.println("\n--- Resumo de Lucro ---");
        System.out.println("Lucro Máximo Encontrado: R$ " + df.format(lucroMaximo));
        System.out.println("Preço Correspondente:   R$ " + df.format(precoLucroMaximo));
        System.out.println("Ingressos Vendidos:     " + ingressosLucroMaximo);
    }
}