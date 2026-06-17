package EstructuraDatos;

import java.util.Stack;

public class AplicacionesAbiertas {

    public static void main(String[] args) {

        Stack<String> aplicaciones = new Stack<>();

        aplicaciones.push("Microsoft Word");
        aplicaciones.push("Spotify");
        aplicaciones.push("Visual Studio Code");

        System.out.println("Aplicacion cerrada: " + aplicaciones.pop());

        System.out.println("\nAplicaciones que permanecen abiertas:");

        for (String app : aplicaciones) {
            System.out.println(app);
        }
    }
}