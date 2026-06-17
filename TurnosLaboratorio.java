package EstructuraDatos;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class TurnosLaboratorio {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        Queue<String> participantes = new LinkedList<>();

        for (int i = 1; i <= 3; i++) {

            System.out.print("Ingrese el participante " + i + ": ");
            participantes.offer(entrada.nextLine());
        }

        System.out.println("\nParticipantes que utilizaran el laboratorio:");

        while (!participantes.isEmpty()) {
            System.out.println(participantes.poll());
        }
    }
}