package EstructuraDatos;

import java.util.ArrayList;
import java.util.Scanner;

public class LocalizarCurso {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        ArrayList<String> cursos = new ArrayList<>();

        cursos.add("Programacion Web");
        cursos.add("Redes");
        cursos.add("Ingenieria de Software");

        System.out.print("Ingrese el nombre del curso a buscar: ");
        String buscado = entrada.nextLine();

        if (cursos.contains(buscado)) {
            System.out.println("El curso se encuentra registrado.");
        } else {
            System.out.println("El curso no fue encontrado.");
        }
    }
}