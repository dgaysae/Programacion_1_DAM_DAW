package unidad01;

import java.util.Scanner;

/**
 * La solución al error del ejemplo anterior es la siguiente:
 * <p>
 *     El error que se produce (normalmente una NoSuchElementException) ocurre porque el método .close() de un
 *     Scanner propagará el cierre hacia su flujo subyacente (InputStream), cerrando definitivamente el flujo de la
 *     consola.
 * </p>
 * <p>
 *     ¿Aún sigue siendo algo complicado de entender? Veámoslo de otra forma.
 *     <br>
 *     Imagina que System.in es la puerta principal de un edificio por donde entra toda la información del exterior (el
 *     teclado). El objeto Scanner es un recepcionista que se coloca en esa puerta. Si creamos un recepcionista en una
 *     función y, al terminar, cerramos con .close(), estamos echando abajo la puerta entera.
 * </p>
 * <p>
 *     Si después intentamos poner a otro recepcionista en la siguiente función (new Scanner(System.in)), la entrada al
 *     edificio ya no existe. System.in se cierra a nivel de la Máquina Virtual de Java (JVM) y no se puede volver a
 *     abrir en lo que dura el programa.
 * </p>
 * <p>
 *     ¿Cómo resolvemos esto?
 *     Siguiendo las normas de buenas prácticas, lo recomendable es <strong>no cerrar nunca el Scanner</strong> cuando
 *     apunta a System.in. La JVM se encargará de limpiar el flujo de la consola al finalizar el programa. La forma
 *     correcta de estructurarlo en funciones es:
 *     <ul>
 *         <li>Instanciar el Scanner en el main y pasarlo como parámetro...</li>
 *         <li>...o bien utilizar una única instancia compartida</li>
 *     </ul>
 * </p>
 * <p>
 *     Veamos la primera forma en este ejemplo.
 * </p>
 *
 * @author Diego Gay Sáez
 */
public class _10_EntradaSalidaEjemplo01b {
    public static void main(String[] args) {
        Scanner leeTeclado = new Scanner(System.in);

        String nombreTeclado = leerNombre(leeTeclado); // pasamos la variable de tipo Scanner como parámetro
        int edad = leerNumero(leeTeclado); // pasamos la variable de tipo Scanner como parámetro

        System.out.println("De acuerdo, " + nombreTeclado + ". Tienes " + edad + " años.");
    }

    /**
     * Pasamos como parámetro una variable de tipo Scanner.
     * @return Número introducido desde la consola
     */
    public static int leerNumero(Scanner sc) {
        System.out.println("Cuántos años tienes?");
        int num = sc.nextInt();
        return num;
    }

    /**
     * Pasamos como parámetro una variable de tipo Scanner.
     * @return Nombre introducido desde la consola
     */
    public static String leerNombre(Scanner sc) {
        System.out.println("Cómo te llamas? ");
        String nomb = sc.next();
        return nomb;
    }
}