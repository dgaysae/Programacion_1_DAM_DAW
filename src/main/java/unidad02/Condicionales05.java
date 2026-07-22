package unidad02;

/**
 * <p>
 *     Este es una evolución del ejemplo anterior, donde se pide al usuario una clave y se le permiten
 *     hasta 3 intentos.
 *     <br>
 *     Para ello usamos el bucle while con el contador intentos.
 * </p>
 * @author Diego Gay Sáez
 * @see Condicionales02
 * @todo Usa otros bucles (DO-WHILE o FOR) para que el programa funcione exactamente igual.
 */
public class Condicionales05 {

    public static void main(String[] args) {
        
        String clave = "ffff";
        int intentos = 0;
        final String CLAVE_VALIDA = "asdf";
        final int MAXIMO_INTENTOS = 3;
        boolean esClaveCorrecta = clave.equals(CLAVE_VALIDA);
        
        while (!esClaveCorrecta && intentos < MAXIMO_INTENTOS) {
            
            if (esClaveCorrecta) {
                System.out.println("Acceso permitido!!!");
            }
            else {
                System.out.println("Clave errónea.");
                clave = "asdf";
            }
            esClaveCorrecta = clave.equals(CLAVE_VALIDA);
            intentos++;
        }
        
        System.out.println("Fin de la ejecución ------");
    }
}
