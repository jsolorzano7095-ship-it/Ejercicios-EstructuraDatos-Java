package EstructuraDatos;

import java.util.Scanner;

public class PotenciaNumero {

    public static int elevarNumero(int base, int exponente) {

        if (exponente == 0) {
            return 1;
        }

        return base * elevarNumero(base, exponente - 1);
    }

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese la base: ");
        int numeroBase = entrada.nextInt();

        System.out.print("Ingrese el exponente: ");
        int potencia = entrada.nextInt();

        System.out.println("El resultado es: "
                + elevarNumero(numeroBase, potencia));
    }
}