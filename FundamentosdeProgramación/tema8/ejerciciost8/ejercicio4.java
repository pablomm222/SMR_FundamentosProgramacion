package FundamentosdeProgramación.tema8.ejerciciost8;

import java.util.Scanner;

public class ejercicio4 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Introduce un límite: ");
        int limite = sc.nextInt();
        int par = 2;
        while (par <= limite) {
            System.out.println(par);
            par += 2;
            
        }
    }
    
}
