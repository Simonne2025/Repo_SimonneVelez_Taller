package Estructuras_Repetitivas;

import java.util.Scanner;

public class Comparacion_Ciclos {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n;
        int sumaWhile = 0;
        int sumaDoWhile = 0;
        int sumaFor = 0;
        int i;

        System.out.print("Ingrese N: ");
        n = sc.nextInt();

        if (n >= 1) {

            i = 1;
            while (i <= n) {
                sumaWhile = sumaWhile + i;
                i++;
            }

            i = 1;
            do {
                sumaDoWhile = sumaDoWhile + i;
                i++;
            } while (i <= n);

            for (i = 1; i <= n; i++) {
                sumaFor = sumaFor + i;
            }

            System.out.println("Suma con while: " + sumaWhile);
            System.out.println("Suma con do-while: " + sumaDoWhile);
            System.out.println("Suma con for: " + sumaFor);

            if (sumaWhile != sumaDoWhile || sumaWhile != sumaFor) {
                System.out.println("Revisar implementación");
            }
        }
    }
}


/**
 * run:
Ingrese N: 5
Suma con while: 15
Suma con do-while: 15
Suma con for: 15
BUILD SUCCESSFUL (total time: 9 seconds)
 */