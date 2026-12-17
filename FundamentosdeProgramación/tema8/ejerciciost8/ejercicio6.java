package FundamentosdeProgramación.tema8.ejerciciost8;

import java.util.Scanner;

public class ejercicio6 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce el tamaño de 3 archivos en MB: ");
        int leidos = 0;
        int total = 0;
        while (leidos < 3) {
            System.out.println("Tamaño en MB: ");
            int tamano = sc.nextInt();
            total += tamano;
            leidos++;
            System.out.println("Total : " + total + " MB ");
            
        }
        sc.close();
    }
    
}
