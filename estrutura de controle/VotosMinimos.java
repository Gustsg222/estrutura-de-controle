import java.util.Scanner;
public class VotosMinimos {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
     
        int[] votos = new int[7]; 
        int total = 0;
        int v;

        System.out.println("Votos (1-4, 5=Nulo, 6=Branco. 0 p/ sair):");

        while (true) {
            System.out.print("> ");
            v = s.nextInt();
            
            if (v == 0) break;
            
            if (v >= 1 && v <= 6) {
                votos[v]++;
                total++;
            } else {
                System.out.println("Inválido.");
            }
        }
        s.close();

      
        int nulos = votos[5];
        int brancos = votos[6];

        System.out.println("\n--- RESULTADOS ---");
        System.out.println("Total de votos: " + total);

        for (int i = 1; i <= 4; i++) {
            System.out.println("Cand " + i + ": " + votos[i] + " votos");
        }
        
        System.out.println("Nulos: " + nulos + " votos");
        System.out.println("Brancos: " + brancos + " votos");

        if (total > 0) {
            System.out.printf("%% Nulos: %.2f%%%n", (double) nulos / total * 100);
            System.out.printf("%% Brancos: %.2f%%%n", (double) brancos / total * 100);
        }
    }
}