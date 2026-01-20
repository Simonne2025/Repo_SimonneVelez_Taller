package Estructuras_Selectivas;

import java.util.Scanner;
import java.util.Random;

public class Switch_Case {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random ale = new Random();

        int opcion;
        double a, b;

        System.out.println("1. Sumar");
        System.out.println("2. Restar");
        System.out.println("3. Multiplicar");
        System.out.println("4. Dividir");
        System.out.print("Seleccione una opción: ");
        opcion = sc.nextInt();

        a = ale.nextInt(10) + 1;
        b = ale.nextInt(10);   // puede ser 0 para probar división

        System.out.println("Número 1: " + a);
        System.out.println("Número 2: " + b);

        switch (opcion) {
            case 1:
                System.out.println("Resultado: " + (a + b));
                break;
            case 2:
                System.out.println("Resultado: " + (a - b));
                break;
            case 3:
                System.out.println("Resultado: " + (a * b));
                break;
            case 4:
                if (b == 0) {
                    System.out.println("No se puede dividir para cero");
                } else {
                    System.out.println("Resultado: " + (a / b));
                }
                break;
            default:
                System.out.println("Opción inválida");
        }
    }
}


/**
 * run:
1. Sumar
2. Restar
3. Multiplicar
4. Dividir
Seleccione una opción: 1
Número 1: 9.0
Número 2: 2.0
Resultado: 11.0
BUILD SUCCESSFUL (total time: 3 seconds)
 */