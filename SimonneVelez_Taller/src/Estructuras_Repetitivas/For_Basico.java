package Estructuras_Repetitivas;

import java.util.Scanner;

public class For_Basico {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n;

        System.out.print("Ingrese un número: ");
        n = sc.nextInt();

        if (n > 0) {
            for (int i = 1; i <= 12; i++) {
                System.out.println(n + " x " + i + " = " + (n * i));
            }
        }
    }
}

/**
 * run:
Ingrese un número: 8
8 x 1 = 8
8 x 2 = 16
8 x 3 = 24
8 x 4 = 32
8 x 5 = 40
8 x 6 = 48
8 x 7 = 56
8 x 8 = 64
8 x 9 = 72
8 x 10 = 80
8 x 11 = 88
8 x 12 = 96
BUILD SUCCESSFUL (total time: 3 seconds) 
 */