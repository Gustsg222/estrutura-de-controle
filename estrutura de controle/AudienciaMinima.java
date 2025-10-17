import java.util.Scanner;

public class AudienciaMinima {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
       
        int[] canais = {4, 5, 7, 12};
        int[] aud = new int[4]; 
        int total = 0;
        int canal;

        System.out.println("Canais (4, 5, 7, 12). Digite 0 p/ sair.");

        do {
            System.out.print("Canal: ");
            canal = s.nextInt();
            if (canal == 0) break;
            
            int index = -1;
            for(int i = 0; i < 4; i++) {
                if (canais[i] == canal) {
                    index = i;
                    break;
                }
            }

            if (index != -1) {
                System.out.print("Telespectadores: ");
                int telesp = s.nextInt();
                if (telesp > 0) {
                    aud[index] += telesp;
                    total += telesp;
                }
            } else {
                System.out.println("Canal inválido.");
            }
        } while (true);

        s.close();

        System.out.println("\n--- RESULTADOS ---");
        if (total == 0) {
            System.out.println("Sem dados.");
            return;
        }

        System.out.printf("Total Geral: %d%n", total);
        for (int i = 0; i < 4; i++) {
            double perc = (double) aud[i] / total * 100;
            System.out.printf("Canal %d: %.2f%%%n", canais[i], perc);
        }
    }
}