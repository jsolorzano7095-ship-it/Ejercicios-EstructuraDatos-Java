package EstructuraDatos;

import java.util.Scanner;
import java.util.Stack;

public class InvertirCadena {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese una palabra o frase: ");
        String texto = entrada.nextLine();

        Stack<Character> caracteres = new Stack<>();

        for (char letra : texto.toCharArray()) {
            caracteres.push(letra);
        }

        System.out.print("Texto invertido: ");

        while (!caracteres.isEmpty()) {
            System.out.print(caracteres.pop());
        }
    }
}