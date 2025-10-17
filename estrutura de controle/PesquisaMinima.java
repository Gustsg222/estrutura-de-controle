import java.util.Scanner;

public class PesquisaMinima {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int sim = 0, nao = 0, mSim = 0, hNao = 0, hTotal = 0;

        System.out.println("10x (Sexo S/N):");

        for (int i = 0; i < 10; i++) {
            String sx = s.next().toUpperCase(); 
            String rs = s.next().toUpperCase();

            if (rs.equals("S")) sim++;
            else if (rs.equals("N")) nao++;

            if (sx.equals("F") && rs.equals("S")) mSim++;
            
            if (sx.equals("M")) {
                hTotal++;
                if (rs.equals("N")) hNao++;
            }
        }
        s.close();

        double pHNao = (hTotal > 0) ? (double) hNao / hTotal * 100 : 0.0;

        System.out.println("\n--- Resultados ---");
        System.out.println("Sim: " + sim);
        System.out.println("Nao: " + nao);
        System.out.println("Mulheres Sim: " + mSim);
        System.out.printf("%% Homens Nao: %.2f%%%n", pHNao);
    }
}