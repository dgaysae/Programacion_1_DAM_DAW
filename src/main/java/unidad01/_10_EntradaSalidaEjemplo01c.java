package unidad01;

import java.util.Scanner;

/**
 * La otra solución: utilizar una única instancia compartida
 * Creamos la variable de tipo Scanner en la clase, para poder usarla en cualquier parte dentro de ella (incluidas las
 * funciones). Recuerda lo que vimos en el ámbito de las variables...
 * ¡RECUERDA!
 * Ahora mismo no entendemos el porqué, pero todo lo que creemos dentro de la clase irá precedido de "public static".
 * No te preocupes. Acabarás entendiendo estos palabrejos más adelante.
 *
 * @author Diego Gay Sáez
 */
public class _10_EntradaSalidaEjemplo01c {
    // Variable de tipo Scanner:
    public static Scanner leeTeclado = new Scanner(System.in);

    public static void main(String[] args) {

        String nombreTeclado = leerNombre();  // No pasamos nada como parámetro
        int edad = leerNumero();  // No pasamos nada como parámetro

        System.out.println("De acuerdo, " + nombreTeclado + ". Tienes " + edad + " años.");
    }

    /**
     * No pasamos nada como parámetro.
     * La variable de tipo Scanner "leeTeclado" está declarada en el bloque de código de la clase, por lo que puede
     * usarse en cualquier parte dentro de ella.
     * @return Número introducido desde la consola
     */
    public static int leerNumero() {
        System.out.println("Cuántos años tienes?");
        int num = leeTeclado.nextInt();
        return num;
    }

    /**
     * No pasamos nada como parámetro.
     * La variable de tipo Scanner "leeTeclado" está declarada en el bloque de código de la clase, por lo que puede
     * usarse en cualquier parte dentro de ella.
     * @return Nombre introducido desde la consola
     */
    public static String leerNombre() {
        System.out.println("Cómo te llamas? ");
        String nomb = leeTeclado.next();
        return nomb;
    }
}