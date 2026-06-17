package EstructuraDatos;

import java.util.ArrayList;
import java.util.Scanner;

public class QuitarAsignatura {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        ArrayList<String> talleres = new ArrayList<>();

        talleres.add("Robotica");
        talleres.add("Diseno Grafico");
        talleres.add("Fotografia");

        System.out.print("Ingrese el taller que desea eliminar: ");
        String eliminado = entrada.nextLine();

        if (talleres.remove(eliminado)) {
            System.out.println("Taller eliminado correctamente.");
        } else {
            System.out.println("El taller no existe en la lista.");
        }

        System.out.println("\nTalleres disponibles:");

        for (String taller : talleres) {
            System.out.println(taller);
        }
    }
}