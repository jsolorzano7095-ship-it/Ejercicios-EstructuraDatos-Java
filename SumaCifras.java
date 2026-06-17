package EstructuraDatos;

import java.util.Scanner;

public class SumaCifras {

    public static int calcularSuma(int numero) {

        if (numero == 0) {
            return 0;
        }

        return (numero % 10) + calcularSuma(numero / 10);
    }

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese un numero: ");
        int dato = entrada.nextInt();

        System.out.println("La suma de sus cifras es: " + calcularSuma(dato));
    }
}