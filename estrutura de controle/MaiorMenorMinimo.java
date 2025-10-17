import java.util.Scanner;

public class MaiorMenorMinimo {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        int maior = Integer.MIN_VALUE;
        int menor = Integer.MAX_VALUE;
        int count = 0;
        int valor;

        System.out.println("Valores (+, 0 p/ sair):");

        while (true) {
            valor = s.nextInt();

            if (valor == 0) break;
            
            if (valor > 0) {
                count++;
                if (valor > maior) maior = valor;
                if (valor < menor) menor = valor;
            }
        }
        
        s.close();

        System.out.println("\n--- RESULTADOS ---");

        if (count > 0) {
            System.out.println("Maior: " + maior);
            System.out.println("Menor: " + menor);
        } else {
            System.out.println("Nenhum valor positivo digitado.");
        }
    }
}