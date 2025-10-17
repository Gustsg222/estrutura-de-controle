import java.util.Scanner;

public class MenuFinanceiroMinimo {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int op;

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Novo Salário | 2. Férias | 3. 13º | 4. Sair");
            System.out.print("Opção: ");

            if (s.hasNextInt()) {
                op = s.nextInt();
                s.nextLine(); 
            } else {
                System.out.println("Inválido.");
                s.nextLine(); 
                op = 0;
            }

            try {
                switch (op) {
                    case 1: calcNovoSalario(s); break;
                    case 2: calcFerias(s); break;
                    case 3: calcDecimoTerceiro(s); break;
                    case 4: System.out.println("Saindo."); break;
                    default: 
                }
            } catch (Exception e) {
                System.out.println("Erro na entrada de valor.");
                s.nextLine();
            }
        } while (op != 4);

        s.close();
    }

    static void calcNovoSalario(Scanner s) {
        System.out.print("Salário R$: "); double sal = s.nextDouble();
        double perc;

        if (sal <= 500.00) perc = 0.20;
        else if (sal <= 1000.00) perc = 0.15;
        else if (sal <= 2000.00) perc = 0.10;
        else perc = 0.05;

        System.out.printf("Novo Salário: R$ %.2f%n", sal * (1 + perc));
    }

    static void calcFerias(Scanner s) {
        System.out.print("Salário R$: "); double sal = s.nextDouble();
        System.out.printf("Férias Brutas: R$ %.2f%n", sal * (4.0/3.0)); 
    }

    static void calcDecimoTerceiro(Scanner s) {
        System.out.print("Salário R$: "); double sal = s.nextDouble();
        System.out.print("Meses (1-12): "); int meses = s.nextInt();

        if (meses >= 1 && meses <= 12) {
            System.out.printf("13º Proporcional: R$ %.2f%n", sal * ((double) meses / 12.0));
        } else {
            System.out.println("Meses inválidos.");
        }
    }
}