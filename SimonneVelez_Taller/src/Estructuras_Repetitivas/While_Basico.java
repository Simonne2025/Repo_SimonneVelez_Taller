package Estructuras_Repetitivas;

import java.util.Scanner;

public class While_Basico {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String clave;
        int intentos;

        String correcta = "utpl";
        intentos = 0;

        System.out.print("Ingrese la contraseña: ");
        clave = sc.nextLine();
        intentos++;

        while (!clave.equals(correcta)) {
            System.out.print("Ingrese la contraseña: ");
            clave = sc.nextLine();
            intentos++;
        }

        System.out.println("Acceso concedido en " + intentos + " intento(s)");
    }
}
