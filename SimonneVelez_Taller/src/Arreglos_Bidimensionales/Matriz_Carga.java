package Arreglos_Bidimensionales;

import java.util.Scanner;

/**
 * Solicita filas y columnas (1..10), crea una matriz
 * y la llena por teclado.
 * @author simonnevelez
 * @version 1.0
 */
public class Matriz_Carga {
    public static void main(String[] args) {

        Scanner sc;
        int f, c;
        int[][] matriz;

        sc = new Scanner(System.in);

        do {
            System.out.print("Ingrese número de filas (1 a 10): ");
            f = sc.nextInt();
        } while (f < 1 || f > 10);

        do {
            System.out.print("Ingrese número de columnas (1 a 10): ");
            c = sc.nextInt();
        } while (c < 1 || c > 10);

        matriz = new int[f][c];

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print("Ingrese valor [" + i + "][" + j + "]: ");
                matriz[i][j] = sc.nextInt();
            }
        }

        System.out.println("Matriz cargada");
    }
}
