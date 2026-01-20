package Estructuras_Selectivas;

import java.util.Scanner;

public class If_Simple {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int edad;

        System.out.print("Ingrese su edad: ");
        edad = sc.nextInt();

        if (edad < 0) {
            System.out.println("Edad inválida");
        }

        if (edad >= 18) {
            System.out.println("Acceso permitido");
        }

    }
}

/**
 * run:
Ingrese su edad: 20
Acceso permitido
BUILD SUCCESSFUL (total time: 3 seconds)
 */