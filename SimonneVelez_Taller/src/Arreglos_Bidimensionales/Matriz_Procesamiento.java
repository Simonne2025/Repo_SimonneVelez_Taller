package Arreglos_Bidimensionales;

import java.util.Random;

/**
 * Calcular la suma total de una matriz y la diagonal principal si aplica.
 * @author simonnevelez
 * @version 1.0
 */
public class Matriz_Procesamiento {
    public static void main(String[] args) {

        Random ale = new Random();
        int f = 4;
        int c = 4;
        int[][] matriz;
        int sumaTotal = 0;
        int sumaDiagonal = 0;

        matriz = new int[f][c];

        for (int i = 0; i < f; i++) {
            for (int j = 0; j < c; j++) {
                matriz[i][j] = ale.nextInt(10);
                sumaTotal = sumaTotal + matriz[i][j];
            }
        }

        System.out.println("Matriz:");
        for (int i = 0; i < f; i++) {
            for (int j = 0; j < c; j++) {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }

        System.out.println("\nSuma total = " + sumaTotal);

        if (f == c) {
            for (int i = 0; i < f; i++) {
                sumaDiagonal = sumaDiagonal + matriz[i][i];
            }
            System.out.println("Suma diagonal = " + sumaDiagonal);
        } else {
            System.out.println("Diagonal no aplica");
        }
    }
}


/**
 * run:
Matriz:
8	1	9	5	
9	2	7	6	
5	8	7	2	
6	7	2	9	

Suma total = 93
Suma diagonal = 26
BUILD SUCCESSFUL (total time: 0 seconds)
 */