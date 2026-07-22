package unidad02;

/**
 * <p>
 *     Ejemplo práctico de un IF - ELSE IF - ELSE
 *     <br>
 *     Este programa indica, según el valor de la variable posicionDeLlegada, la medalla correspondiente
 *     a dicha posición.
 * </p>
 * @author Diego Gay Sáez
 * @todo Haz cambios para pedir que la posición se introduzca por consola.
 */
public class Condicionales03 {
    
    public static void main(String[] args) {
        
        int posicionDeLlegada = 4;
        
        if (posicionDeLlegada == 1) {
            System.out.println("ORO");
            System.out.println("Eres un fucking master");
        }
        else if (posicionDeLlegada == 2) {
            System.out.println("PLATA");
        }
        else if (posicionDeLlegada == 3) {
            System.out.println("BRONCE");
        }
        else {
            System.out.println("No hay medalla");
        }
    }
}
