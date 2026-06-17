package EstructuraDatos;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class EntregaEquipos {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        Queue<String> solicitantes = new LinkedList<>();

        for (int i = 1; i <= 3; i++) {

            System.out.print("Ingrese el nombre del solicitante " + i + ": ");
            solicitantes.offer(entrada.nextLine());
        }

        System.out.println("\nProceso de entrega de equipos:");

        while (!solicitantes.isEmpty()) {
            System.out.println("Equipo entregado a: " + solicitantes.poll());
        }
    }
}