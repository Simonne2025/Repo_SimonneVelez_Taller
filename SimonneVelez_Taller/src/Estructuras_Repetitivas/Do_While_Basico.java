package Estructuras_Repetitivas;

import java.util.Scanner;

public class Do_While_Basico {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("1. Saludar");
            System.out.println("2. Mostrar fecha");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();

            if (opcion == 1) {
                System.out.println("Hola usuario");
            } else if (opcion == 2) {
                System.out.println("Funcionalidad no implementada");
            } else if (opcion != 0) {
                System.out.println("Opción inválida");
            }

        } while (opcion != 0);
    }
}

/**
 * run:
1. Saludar
2. Mostrar fecha
0. Salir
Seleccione una opción: 1
Hola usuario
1. Saludar
2. Mostrar fecha
0. Salir
Seleccione una opción: 2
Funcionalidad no implementada
1. Saludar
2. Mostrar fecha
0. Salir
Seleccione una opción: 0
BUILD SUCCESSFUL (total time: 9 seconds)
 */
