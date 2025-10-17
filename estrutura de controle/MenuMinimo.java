import java.util.Scanner;

public class MenuMinimo {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int op;

        do {
            // Menu
            System.out.println("\n--- MENU ---");
            System.out.println("1. Média Aritmética");
            System.out.println("2. Média Ponderada");
            System.out.println("3. Sair");
            System.out.print("Opção: ");

           
            if (s.hasNextInt()) {
                op = s.nextInt();
                s.nextLine(); 

                switch (op) {
                    case 1:
                        calcAritmetica(s);
                        break;
                    case 2:
                        calcPonderada(s);
                        break;
                    case 3:
                        System.out.println("Saindo.");
                        break;
                    default:
                        System.out.println("Opção inválida.");
                }
            } else {
                System.out.println("Entrada inválida.");
                s.nextLine(); 
                op = 0;
            }
        } while (op != 3);

        s.close();
    }

    static void calcAritmetica(Scanner s) {
        System.out.print("Nota 1: "); double n1 = s.nextDouble();
        System.out.print("Nota 2: "); double n2 = s.nextDouble();
        System.out.printf("Média: %.2f%n", (n1 + n2) / 2.0);
    }

    static void calcPonderada(Scanner s) {
        System.out.print("N1, P1: "); double n1 = s.nextDouble(); double p1 = s.nextDouble();
        System.out.print("N2, P2: "); double n2 = s.nextDouble(); double p2 = s.nextDouble();
        System.out.print("N3, P3: "); double n3 = s.nextDouble(); double p3 = s.nextDouble();
        
        double num = (n1 * p1) + (n2 * p2) + (n3 * p3);
        double den = p1 + p2 + p3;

        if (den != 0) {
            System.out.printf("Média: %.2f%n", num / den);
        } else {
            System.out.println("Erro: Soma dos pesos é zero.");
        }
    }
}