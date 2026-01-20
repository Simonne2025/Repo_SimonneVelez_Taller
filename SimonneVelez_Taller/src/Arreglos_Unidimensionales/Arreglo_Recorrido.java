package Arreglos_Unidimensionales;

import java.util.Scanner;

/**
 * Mostrar valores de un arreglo y contar pares e impares.
 * @author simonnevelez
 * @version 1.0
 */
public class Arreglo_Recorrido {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n;
        int[] numeros;
        int pares = 0;
        int impares = 0;

        System.out.print("Ingrese N: ");
        n = sc.nextInt();

        numeros = new int[n];

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Ingrese valor " + (i + 1) + ": ");
            numeros[i] = sc.nextInt();
        }

        System.out.println("Valores ingresados:");
        for (int i = 0; i < numeros.length; i++) {
            System.out.println(numeros[i]);

            if (numeros[i] % 2 == 0) {
                pares++;
            } else {
                impares++;
            }
        }

        System.out.println("Pares: " + pares);
        System.out.println("Impares: " + impares);
    }
}

/**
 * run:
Ingrese N: 5
Ingrese valor 1: 8
Ingrese valor 2: 4
Ingrese valor 3: 3
Ingrese valor 4: 9
Ingrese valor 5: 2
Valores ingresados:
8
4
3
9
2
Pares: 3
Impares: 2
BUILD SUCCESSFUL (total time: 18 seconds)
 */