/*
 * Jostyn Mauricio Solorzano Posligua
 */
package EstructuraDatos;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        int opcion;

        do {

            System.out.println("\nMENU");
            System.out.println("1. Cantidad de Cifras");
            System.out.println("2. Suma de Cifras");
            System.out.println("3. Potencia de un Numero");
            System.out.println("4. Registro de Asignaturas");
            System.out.println("5. Localizar Curso");
            System.out.println("6. Quitar Asignatura");
            System.out.println("7. Pila de Documentos");
            System.out.println("8. Invertir Cadena");
            System.out.println("9. Aplicaciones Abiertas");
            System.out.println("10. Atencion Biblioteca");
            System.out.println("11. Turnos de Laboratorio");
            System.out.println("12. Entrega de Equipos");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = entrada.nextInt();

            System.out.println();

            switch (opcion) {

                case 1:
                    CantidadCifras.main(null);
                    break;

                case 2:
                    SumaCifras.main(null);
                    break;

                case 3:
                    PotenciaNumero.main(null);
                    break;

                case 4:
                    RegistroAsignaturas.main(null);
                    break;

                case 5:
                    LocalizarCurso.main(null);
                    break;

                case 6:
                    QuitarAsignatura.main(null);
                    break;

                case 7:
                    PilaDocumentos.main(null);
                    break;

                case 8:
                    InvertirCadena.main(null);
                    break;

                case 9:
                    AplicacionesAbiertas.main(null);
                    break;

                case 10:
                    AtencionBiblioteca.main(null);
                    break;

                case 11:
                    TurnosLaboratorio.main(null);
                    break;

                case 12:
                    EntregaEquipos.main(null);
                    break;

                case 0:
                    System.out.println("Programa finalizado.");
                    break;

                default:
                    System.out.println("Opcion incorrecta.");
            }

        } while (opcion != 0);
    }
}