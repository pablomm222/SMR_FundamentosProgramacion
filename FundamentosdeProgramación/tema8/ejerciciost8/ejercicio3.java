package FundamentosdeProgramación.tema8.ejerciciost8;

import java.util.Scanner;

public class ejercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Trabajos pendientes: ");
        int pendientes = sc.nextInt();
        while (pendientes > 0) {
            pendientes--;
            System.out.println("Quedan: " + pendientes);
            
        }

        sc.close();
    }
    
}
