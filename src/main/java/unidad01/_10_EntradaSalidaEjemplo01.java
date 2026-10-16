package unidad01;

import java.util.Scanner;

/**
 * <p>
 * Vamos a ver un ejemplo usando algunos conceptos vistos en clase.
 * </p>
 * Vamos a hacer un programa que haga lo mismo que el anterior, pero usando dos funciones:
 * <ul>
 *     <li>La función leerNumero(), que se encargará de pedir un número por pantalla y devolverlo.</li>
 *     <li>La función leerNombre(), que pedirá un nombre (texto) y lo devolverá.</li>
 * </ul>
 * <p>
 *     <strong>SPOILER:</strong> el ejemplo va a fallar. La pregunta es: ¿por qué?
 * </p>
 *
 * @author Diego Gay Sáez
 */
public class _10_EntradaSalidaEjemplo01 {
    public static void main(String[] args) {
        // Pedimos al usuario un dato:
        System.out.println("Cómo te llamas? ");

        /*
        Creamos la variable donde guardaremos el número que introduzcan desde teclado
        y le asignamos a la variable el valor que se haya introducido desde teclado.
        Esta instrucción para la ejecución del programa hasta
        que el usuario pulse INTRO:
         */
        String nombreTeclado = leerNombre();

        System.out.println("Hola, " + nombreTeclado);

        // Con la misma variable, podemos leer de teclado distintos tipos de datos:
        System.out.println("Cuántos años tienes, " + nombreTeclado + "?");
        int edad = leerNumero();

        System.out.println("De acuerdo, " + nombreTeclado + ". Tienes " + edad + " años.");
    }

    /**
     * Creamos la variable leeTeclado de tipo Scanner dentro de la función.
     * Esto significa que cuando la función finalice su ejecución, la variable
     * leeTeclado dejará de existir.
     * @return Número introducido desde la consola
     */
    public static int leerNumero() {
        Scanner leeTeclado = new Scanner(System.in);
        int num = leeTeclado.nextInt();
        leeTeclado.close();

        return num;
    }

    /**
     * Creamos la variable leeTeclado de tipo Scanner dentro de la función.
     * Esto significa que cuando la función finalice su ejecución, la variable
     * leeTeclado dejará de existir.
     * @return Nombre introducido desde la consola
     */
    public static String leerNombre() {
        Scanner leeTeclado = new Scanner(System.in);
        String nomb = leeTeclado.next();
        leeTeclado.close();

        return nomb;
    }
}