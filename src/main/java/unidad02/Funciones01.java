package unidad02;

/**
 * <p>
 *     Las funciones son subprogramas, bloques de código con un nombre y (opcionalmente) unos parámetros de entrada.
 *     <br>
 *     Pueden realizar una tarea y devolver o no un resultado:
 *     <ul>
 *         <li>Si devuelven un resultado, pueden ser o formar parte de una expresión que admita datos del mismo tipo
 *         que la función.</li>
 *         <li>Si no devuelven ningún valor, deben ejecutarse sin más, sin formar parte de otras expresiones.</li>
 *     </ul>
 * </p>
 * @author Diego Gay Sáez
 */
public class Funciones01 {

    public static void main(String[] args) {
        int num1;
        String texto = "";
        
        System.out.println("main > hola");

        /*
        Funciones que no devuelven ningún valor.
        Simplemente realizan una tarea y listo.
        Estas funciones no pueden usarse como expresiones, ya que no devuelven ningún valor.
        */
        saludar();
        saludar("Anselmo");
        saludar("Anselmo", "Peláez Gurrutxaga");

        /*
        Funciones que devuelven valores.
        Realizan una tarea y devuelven el resultado.
        Estas funciones SI PUEDEN USARSE COMO EXPRESIONES, ya que devuelven un valor.
        */
        texto = nombreCompleto("Anselmo", "Peláez Gurrutxaga");
        System.out.println("El resultado devuelto por nombreCompleto es: " + texto);
        
        System.out.println("Fin del programa!");
    }

    /**
     * Esta función simplemente muestra un saludo por consola.
     */
    public static void saludar() {
        System.out.println("Hola, usuario!");
    }

    /**
     * Similar a la anterior, pero admite un parámetro.
     * @param nombre Parámetro para personalizar el saludo.
     */
    public static void saludar(String nombre) {
        System.out.printf("Hola, %s! \n", nombre);
    }

    /**
     * En esta caso admite dos parámetros para que el saludo sea aún más personalizado.
     * @param nombre Primer parámetro.
     * @param apellidos Segundo parámetro.
     */
    public static void saludar(String nombre, String apellidos) {
        System.out.printf("Hola, %s %s! \n", nombre, apellidos);
    }

    /**
     * Función similar a la anterior, pero en este caso DEVUELVE UN VALOR de tipo String.
     * @param nombre Primer parámetro.
     * @param apellidos Segundo parámetro.
     * @return Nombre completo (nombre y apellidos)
     */
    public static String nombreCompleto(String nombre, String apellidos) {
        String completo = nombre + " " + apellidos;
        System.out.printf("El nombre completo es: %s \n", completo);
        
        return completo;
    }
}
