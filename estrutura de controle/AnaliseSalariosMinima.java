import java.util.Scanner;

public class AnaliseSalariosMinima {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        double sS = 0; 
        int total = 0;
        int m200 = 0; 
        int mIdade = Integer.MIN_VALUE; 
        int nIdade = Integer.MAX_VALUE; 
        
        double nSalario = Double.MAX_VALUE; 
        int iNS = 0; 
        String sNS = ""; 

        System.out.println("Idade (negativa p/ sair), Sexo(M/F), Salário:");

        int idade;
        while (true) {
            System.out.print("> ");
            idade = s.nextInt();
            if (idade < 0) break;
            
            String sexo = s.next().toUpperCase();
            double salario = s.nextDouble();

            sS += salario;
            total++;

            if (idade > mIdade) mIdade = idade;
            if (idade < nIdade) nIdade = idade;
            
            if (sexo.equals("F") && salario <= 200.00) {
                m200++;
            }

            if (salario < nSalario) {
                nSalario = salario;
                iNS = idade;
                sNS = sexo;
            }
        }
        s.close();

        
        double mS = total > 0 ? sS / total : 0.0;

        System.out.println("\n--- RELATÓRIO ---");
        System.out.printf("Média Salários: R$ %.2f%n", mS);
        System.out.println("Maior Idade: " + mIdade);
        System.out.println("Menor Idade: " + nIdade);
        System.out.println("Mulheres <= R$200: " + m200);
        
        if (total > 0) {
            System.out.printf("Pessoa c/ Menor Salário (R$ %.2f): Idade %d, Sexo %s%n", nSalario, iNS, sNS);
        }
    }
}