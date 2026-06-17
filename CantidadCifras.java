package EstructuraDatos;

import java.util.Scanner;

public class CantidadCifras {

    public static int obtenerCantidad(int numero) {

        if (numero < 10) {
            return 1;
        }

        return 1 + obtenerCantidad(numero / 10);
    }

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite un numero entero: ");
        int valor = entrada.nextInt();

        System.out.println("La cantidad de cifras es: " + obtenerCantidad(valor));
    }
}
