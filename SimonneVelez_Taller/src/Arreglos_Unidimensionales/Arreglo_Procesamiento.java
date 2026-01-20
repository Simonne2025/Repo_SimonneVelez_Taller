package Arreglos_Unidimensionales;

import java.util.Scanner;

/**
 * Calcular mayor, menor y promedio de un arreglo.
 * @author simonnevelez
 * @version 1.0
 */
public class Arreglo_Procesamiento {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n;
        int[] numeros;
        int mayor, menor;
        int suma = 0;
        double promedio;

        do {
            System.out.print("Ingrese N (1..50): ");
            n = sc.nextInt();
        } while (n < 1 || n > 50);

        numeros = new int[n];

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Ingrese valor " + (i + 1) + ": ");
            numeros[i] = sc.nextInt();
        }

        mayor = numeros[0];
        menor = numeros[0];

        for (int i = 0; i < numeros.length; i++) {
            suma = suma + numeros[i];

            if (numeros[i] > mayor) {
                mayor = numeros[i];
            }

            if (numeros[i] < menor) {
                menor = numeros[i];
            }
        }

        promedio = (double) suma / numeros.length;

        System.out.println("Mayor: " + mayor);
        System.out.println("Menor: " + menor);
        System.out.printf("Promedio: %.2f\n", promedio);
    }
}

/**
 * run:
Ingrese N (1..50): 6
Ingrese valor 1: 4
Ingrese valor 2: 8
Ingrese valor 3: 2
Ingrese valor 4: 0
Ingrese valor 5: 6
Ingrese valor 6: 10
Mayor: 10
Menor: 0
Promedio: 5,00
BUILD SUCCESSFUL (total time: 29 seconds)
 */