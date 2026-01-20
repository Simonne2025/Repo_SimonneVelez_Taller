package Arreglos_Bidimensionales;

import java.util.Random;

/**
 * Mostrar una matriz y calcular la suma de cada fila.
 * @author simonnevelez
 * @version 1.0
 */
public class Matriz_Recorrido {
    public static void main(String[] args) {

        Random ale = new Random();
        int f = 5;
        int c = 4;
        int[][] matriz;
        int suma;

        matriz = new int[f][c];

        for (int i = 0; i < f; i++) {
            for (int j = 0; j < c; j++) {
                matriz[i][j] = ale.nextInt(10);
            }
        }

        System.out.println("Matriz:");
        for (int i = 0; i < f; i++) {
            suma = 0;
            for (int j = 0; j < c; j++) {
                System.out.print(matriz[i][j] + "\t");
                suma = suma + matriz[i][j];
            }
            System.out.println();
            System.out.println("Fila " + (i + 1) + " -> suma = " + suma);
        }
    }
}

/**
 * run:
Matriz:
5	0	0	5	
Fila 1 -> suma = 10
4	4	2	8	
Fila 2 -> suma = 18
8	5	6	6	
Fila 3 -> suma = 25
6	4	4	5	
Fila 4 -> suma = 19
2	2	7	5	
Fila 5 -> suma = 16
BUILD SUCCESSFUL (total time: 0 seconds)
 */