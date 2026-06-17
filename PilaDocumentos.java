package EstructuraDatos;

import java.util.Scanner;
import java.util.Stack;

public class PilaDocumentos {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        Stack<String> documentos = new Stack<>();

        for (int i = 1; i <= 3; i++) {

            System.out.print("Ingrese el nombre del documento " + i + ": ");
            documentos.push(entrada.nextLine());
        }

        System.out.println("\nDocumentos almacenados:");

        while (!documentos.isEmpty()) {
            System.out.println(documentos.pop());
        }
    }
}