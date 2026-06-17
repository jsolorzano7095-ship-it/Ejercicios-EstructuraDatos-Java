package EstructuraDatos;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class AtencionBiblioteca {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        Queue<String> visitantes = new LinkedList<>();

        for (int i = 1; i <= 3; i++) {

            System.out.print("Ingrese el nombre del visitante " + i + ": ");
            visitantes.offer(entrada.nextLine());
        }

        System.out.println("\nOrden de atencion:");

        while (!visitantes.isEmpty()) {
            System.out.println(visitantes.poll());
        }
    }
}