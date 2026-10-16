package unidad01;

import java.util.Scanner;

/**
 * Desde el comienzo sabemos cómo hacer que nuestro programa envíe información al usuario
 * usando el System.out.println.
 * <p>
 * Pero ¿cómo hacer para que el usuario envíe datos a nuestro programa?
 * </p>
 * En el apéndice "10. Apéndice. Entrada y salida por consola" de la unidad 1 se explica. Veámoslo
 * aquí en la práctica
 *
 * @author Diego Gay Sáez
 */
public class _10_EntradaSalida {
    public static void main(String[] args) {
        /*
        Creamos la variable leeTeclado de tipo Scanner.
        Este tipo de dato es una clase y nos permitirá asignar a esta
        variable un objeto.
        Pero aún no sabemos qué es eso (¿un objeto? ¿WTF?), así que
        por el momento nos quedamos con la forma de crearlo y la memorizamos:
        */
        Scanner leeTeclado = new Scanner(System.in);

        // Pedimos al usuario un dato:
        System.out.println("Cómo te llamas? ");

        // Creamos la variable donde guardaremos el número que introduzcan desde teclado:
        String nombreTeclado;

        /*
        Asigno a la variable el valor que se haya introducido desde teclado.
        Esta instrucción para la ejecución del programa hasta
        que el usuario pulse INTRO:
         */
        nombreTeclado = leeTeclado.next();

        System.out.println("Hola, " + nombreTeclado);

        // Con la misma variable, podemos leer de teclado distintos tipos de datos:
        System.out.println("Cuántos años tienes, " + nombreTeclado + "?");
        int edad = leeTeclado.nextInt();

        System.out.println("De acuerdo, " + nombreTeclado + ". Tienes " + edad + " años.");

        /*
        Es buena costumbre cerrar la variable de tipo Scanner AL FINAL, JUSTO
        ANTES DE FINALIZAR EL PROGRAMA.
        Aunque ya veremos que para este objeto (Scanner) no es imprescindible...
         */
        leeTeclado.close();
    }
}
