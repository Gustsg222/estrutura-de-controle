import java.util.Scanner;
import java.util.Arrays;

public class OrdenacaoGruposSimplificado {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[][] grupos = new double[5][4];
        String[] labels = {"A", "B", "C", "D"};

        
        System.out.println("--- Leitura dos 5 Grupos de 4 Valores ---");
        for (int i = 0; i < 5; i++) {
            System.out.println("\nGrupo " + (i + 1) + ":");
            for (int j = 0; j < 4; j++) {
                System.out.print("Digite o valor " + labels[j] + ": ");
                
                while (!scanner.hasNextDouble()) {
                    System.out.println("Entrada inválida. Digite um número.");
                    scanner.next(); 
                    System.out.print("Digite o valor " + labels[j] + ": ");
                }
                grupos[i][j] = scanner.nextDouble();
            }
        }
        
        
        System.out.println("\n--- Valores Lidos (Ordem Original) ---");
        exibirGrupos(grupos);
        
        
        System.out.println("\n--- Valores Ordenados (Ordem Crescente) ---");
        
        double[][] gruposCrescente = copiarGrupos(grupos);
        for (double[] grupo : gruposCrescente) {
            Arrays.sort(grupo); 
        }
        exibirGrupos(gruposCrescente);
        
        
        System.out.println("\n--- Valores Ordenados (Ordem Decrescente) ---");
        double[][] gruposDecrescente = copiarGrupos(grupos);
        for (double[] grupo : gruposDecrescente) {
            Arrays.sort(grupo);
            inverterArray(grupo); 
        }
        exibirGrupos(gruposDecrescente);

        scanner.close();
    }

    
    public static void exibirGrupos(double[][] grupos) {
        for (int i = 0; i < grupos.length; i++) {
            System.out.println("Grupo " + (i + 1) + ": " + Arrays.toString(grupos[i])
                .replace("[", "").replace("]", "")); 
        }
    }

    
    public static double[][] copiarGrupos(double[][] original) {
        double[][] copia = new double[original.length][];
        for (int i = 0; i < original.length; i++) {
            
            copia[i] = Arrays.copyOf(original[i], original[i].length); 
        }
        return copia;
    }

    
    public static void inverterArray(double[] array) {
        for (int i = 0; i < array.length / 2; i++) {
            double temp = array[i];
            array[i] = array[array.length - 1 - i];
            array[array.length - 1 - i] = temp;
        }
    }
}