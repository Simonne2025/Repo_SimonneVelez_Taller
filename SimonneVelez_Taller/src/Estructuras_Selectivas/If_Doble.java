package Estructuras_Selectivas;

import java.util.Scanner;

public class If_Doble {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int nota;

        System.out.print("Ingrese la nota final: ");
        nota = sc.nextInt();

        if (nota < 0 || nota > 100) {
            System.out.println("Nota inválida");
        } else {
            if (nota >= 70) {
                System.out.println("Aprobado");
            } else {
                System.out.println("Reprobado");
            }
        }
    }
}


/**
 * run:
Ingrese la nota final: 100
Aprobado
BUILD SUCCESSFUL (total time: 4 seconds)
 */