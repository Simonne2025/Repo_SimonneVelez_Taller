package Estructuras_Selectivas;

import java.util.Scanner;

public class If_Anidado {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int puntaje;

        System.out.print("Ingrese el puntaje: ");
        puntaje = sc.nextInt();

        if (puntaje < 0 || puntaje > 100) {
            System.out.println("Puntaje inválido");
        } else {
            if (puntaje >= 90) {
                System.out.println("Excelente");
            } else {
                if (puntaje >= 70) {
                    System.out.println("Bueno");
                } else {
                    System.out.println("En proceso");
                }
            }
        }
    }
}


/**
 * run:
Ingrese el puntaje: 10
En proceso
BUILD SUCCESSFUL (total time: 5 seconds)
 */