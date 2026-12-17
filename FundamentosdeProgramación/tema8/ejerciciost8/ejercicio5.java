package FundamentosdeProgramación.tema8.ejerciciost8;

import java.util.Scanner;

public class ejercicio5 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce un número");
        int numero = sc.nextInt();
        int factor = 1;
        while (factor <= 10) {
            int producto = numero * factor;
            System.out.println(numero + " x " + factor + " = " + producto);
            factor++;
            
        }
        sc.close();
    }
    
}
