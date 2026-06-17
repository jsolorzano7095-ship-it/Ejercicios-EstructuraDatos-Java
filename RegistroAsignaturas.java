package EstructuraDatos;

import java.util.ArrayList;
import java.util.Scanner;

public class RegistroAsignaturas {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        ArrayList<String> asignaturas = new ArrayList<>();

        for (int i = 1; i <= 3; i++) {

            System.out.print("Ingrese la asignatura " + i + ": ");
            asignaturas.add(entrada.nextLine());
        }

        System.out.println("\nAsignaturas registradas:");

        for (String materia : asignaturas) {
            System.out.println("- " + materia);
        }
    }
}
