public class TabuadasDe1a10 {

    public static void main(String[] args) {
        System.out.println("--- Tabuadas de 1 a 10 ---");

       
        for (int base = 1; base <= 10; base++) {
            System.out.println("\nTabuada do " + base + ":");

            
            for (int i = 1; i <= 10; i++) {
                
                System.out.println(base + " x " + i + " = " + (base * i));
            }
        }
    }
}