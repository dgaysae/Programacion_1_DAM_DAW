package unidad02;

import java.util.Scanner;

/**
 * <p>
 *     En este caso vemos las tres formas de usar la sentencia IF:
 *     <ul>
 *         <li>if a secas, que evalúa una condición y, si se cumple, ejecuta un bloque de instrucciones</li>
 *         <li>if-else, que evalúa una condición y, si se cumple, ejecuta un bloque de instrucciones. Pero si
 *         no se cumple, ejecuta otro bloque.</li>
 *         <li>if-else if-else, que evalúa una condición tras otra. Si encuentra una que sea verdadera, ejecuta un
 *         bloque de instrucciones y sale del IF. Si no, evalúa la siguiente hasta llegar al final.</li>
 *     </ul>
 * </p>
 * @author Diego Gay Sáez
 */
public class Condicionales01 {

    public static void main(String[] args) {
        Scanner leerTeclado = new Scanner(System.in);
        System.out.println("Indica una edad: ");
        int edadPersona = leerTeclado.nextInt();

        /*
        Versión 1 - Condicional simple (if)
        El problema es que se evalúan SIEMPRE las tres condiciones, aunque
        solo se cumpla una de ellas.
        */
        System.out.println("Versión 1 - Condicional simple (if)");
        System.out.println("¿Es un adulto?");

        if (edadPersona > 18) {
            System.out.println("Esta persona es mayor de edad");
        }

        if (edadPersona == 18) {
            System.out.println("Esta persona aún es adolescente");
        }

        if (edadPersona < 18) {
            System.out.println("No, esta persona es menor de edad");
        }

        System.out.println("Fin de las comprobaciones");

        System.out.println("-----------------------------------");

        /*
        Versión 2 - Condicional doble (if-else)
        Observamos que solo se evalúa una condición o su contraria.
        */
        System.out.println("Versión 2 - Condicional doble (if-else)");
        System.out.println("¿Es un adulto?");

        if (edadPersona >= 18) {
            System.out.println("Esta persona es mayor de edad");
        }
        else {
            System.out.println("No, esta persona es menor de edad");
        }

        System.out.println("Fin de las comprobaciones");

        System.out.println("-----------------------------------");

        /*
        Versión 3 - Condicional múltiple (if-else if-else)
        Observamos que no se evalúan todas las condiciones. Si se encuentra una
        que sea cierta, no se evalúan las siguientes.
        */
        System.out.println("Versión 2 - Condicional doble (if-else)");
        System.out.println("¿Es un adulto?");

        if (edadPersona > 18) {
            System.out.println("Esta persona es mayor de edad");
        }
        else if (edadPersona == 18) {
            System.out.println("Esta persona aún es adolescente");
        }
        else {
            System.out.println("No, esta persona es menor de edad");
        }

        System.out.println("Fin de las comprobaciones");

        leerTeclado.close();
    }

}
