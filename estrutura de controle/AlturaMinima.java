import java.util.Scanner;

public class AlturaMinima {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        double soma = 0;
        int count = 0;
        int idade;

       
        while ((idade = s.nextInt()) > 0) {
            double altura = s.nextDouble();
            
          
            if (idade > 50) {
                soma += altura;
                count++;
            }
        }
        s.close();

     
        if (count > 0) {
           
            System.out.printf("%.2f%n", soma / count);
        } else {
            
            System.out.println("0.00");
        }
    }
}