package unidad02.ejercicios;

import java.util.Scanner;

/**
 * Selecciona candidatos para una entrevista de trabajo.
 * Un candidato es apto si posee al menos dos de estos títulos relacionados
 * con la informática: doctorado, máster, grado o FP de grado superior.
 *
 * @author diego
 * @version 1.0
 */
public class CandidatosPuestoTrabajo_v2 {
    // Número mínimo de títulos exigidos para pasar a la entrevista.
    public static final int TITULOS_MINIMOS = 2;

    public static void main(String[] args) {
        Scanner leerTeclado = new Scanner(System.in);
        int numTitulos = 0;
        String respuesta;

        numTitulos += tituloEn(leerTeclado,"¿Tiene un doctorado en informática? (s/n): ");
        numTitulos += tituloEn(leerTeclado,"¿Tiene un máster en informática? (s/n): ");
        numTitulos += tituloEn(leerTeclado,"¿Tiene un grado en informática? (s/n): ");
        numTitulos += tituloEn(leerTeclado,"¿Tiene un CFGS de informática? (s/n): ");

        if (numTitulos >= TITULOS_MINIMOS) {
            System.out.println("Candidato APTO (" + numTitulos
                    + " títulos). Le citaremos para la entrevista.");
        } else {
            System.out.println("Candidato NO APTO (" + numTitulos
                    + " títulos). Se requieren al menos " + TITULOS_MINIMOS + ".");
        }

        leerTeclado.close();
    }

    /**
     * Pregunta por consola al usuario y espera una respuesta S o N (no case sensitive).
     * @param leerTeclado Scanner para lectura de teclado
     * @param mensaje Pregunta al usuario
     * @return Si la respuesta es afirmativa, devuelve un 1. En caso contrario, un 0.
     */
    private static int tituloEn(Scanner leerTeclado, String mensaje) {
        String respuesta;
        System.out.print(mensaje);
        respuesta = leerTeclado.next();
        if (respuesta.equalsIgnoreCase("s")) {
            return 1;
        }
        return 0;
    }
}
