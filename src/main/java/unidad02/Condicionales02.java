package unidad02;

/**
 * <p>
 *     Ejemplo práctico de un IF - ELSE
 *     <br>
 *     Este programa compara una clave dada (guardada en la variable clave) con la clave guardada en el servidor (que
 *     almacenamos en la constante CLAVE_VALIDA) e indica por consola si es o no la clave correcta.
 * </p>
 * @author Diego Gay Sáez
 * @todo Haz cambios para pedir que la clave se introduzca por consola.
 */
public class Condicionales02 {

    public static void main(String[] args) {
        
        // Esta clave la introduce el usuario:
        String clave = "Asdf";
        
        // Esta clave es la guardada en el servidor:
        final String CLAVE_VALIDA = "asdf";
        
        if (clave.equals(CLAVE_VALIDA)) {
            System.out.println("Access granted!");
        }
        else {
            System.out.println("ERROR! Try again");
        }
    }
}
