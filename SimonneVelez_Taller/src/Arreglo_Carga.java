import java.util.Scanner;

/**
 *
 * @author simonnevelez
 */
public class Arreglo_Carga {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        int[] valores;

        do {
            System.out.print("Ingrese el tamaño del arreglo (1 a 50): ");
            n = sc.nextInt();
        } while (n < 1 || n > 50);
        
        valores = new int[n];

        for (int i = 0; i < valores.length; i++) {
            System.out.print("Ingrese el valor " + (i + 1) + ": ");
            valores[i] = sc.nextInt();
        }

        System.out.println("Carga completada");
    }
}

