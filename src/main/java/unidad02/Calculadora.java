package unidad02;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * <p>
 *     Ejemplo básico de calculadora. Puede realizar operaciones con dos operandos:
 *     <ul>
 *         <li>Suma</li>
 *         <li>Resta</li>
 *         <li>Multiplicación</li>
 *         <li>División</li>
 *     </ul>
 *     Usará la clase <strong>Scanner</strong> para permitir al usuario enviar datos al programa.
 * </p>
 * <p>
 *     Este ejemplo maneja algo que veremos con más detenimiento en unidades posteriores: las excepciones.
 * </p>
 * <p>
 *     También se usan funciones para dividir el código en módulos y, de esa forma, organizarlo con mayor
 *     claridad.
 * </p>
 * @author Diego Gay Sáez
 * @todo Mejora la división, para que el resultado sea más preciso (muestre decimales)
 * @todo Crea y usa el método obtenerDoubleDeTeclado() para permitir números con decimales.
 */
public class Calculadora {

    public static Scanner entradaTeclado = new Scanner(System.in);

    public static void main(String[] args) {
        int iNum1, iNum2, opcion;

        opcion = printMenu();

        if (opcion != 5) {
            // Petición de operandos al usuario
            System.out.println("Introduzca el primer operando: ");
            iNum1 = obtenerEnteroDeTeclado();

            System.out.println("Introduzca el segundo operando: ");
            iNum2 = obtenerEnteroDeTeclado();
            
            switch (opcion) {
                case 1:
                    System.out.printf("%d + %d = %d \n",
                            iNum1,
                            iNum2,
                            iNum1 + iNum2);
                    break;
                case 2:
                    System.out.printf("%d - %d = %d \n",
                            iNum1,
                            iNum2,
                            iNum1 - iNum2);
                    break;
                case 3:
                    System.out.printf("%d * %d = %d \n",
                            iNum1,
                            iNum2,
                            iNum1 * iNum2);
                    break;
                case 4:
                    if (iNum2 != 0) {
                        System.out.printf("%d / %d = %d \n",
                                iNum1,
                                iNum2,
                                iNum1 / iNum2);
                    } else {
                        System.out.println("ERROR! División por cero!");
                    }
                    break;
                default:
                    System.out.println("ERROR! Operación no válida!");
            }
        }

        entradaTeclado.close();
    }

    /**
     * Muestra por consola el menú de opciones a elegir y devuelve
     * la opción seleccionada por el usuario.
     * @return Número de la opción seleccionada.
     */
    public static int printMenu() {
        int opcion = 0;

        System.out.println("1. Sumar");
        System.out.println("2. Restar");
        System.out.println("3. Multiplicar");
        System.out.println("4. Dividir");
        System.out.println("5. Salir");
        System.out.println("----------");

        do {
            System.out.print("Introduzca la operación a realizar: ");
            opcion = obtenerEnteroDeTeclado();
        } while (opcion < 1 || opcion > 5);

        return opcion;
    }

    /**
     * Usa la clase Scanner para obtener el número entero introducido
     * por teclado.
     * Si se introduce otro tipo de dato, devuelve un 0.
     * @return Número introducido por el usuario
     */
    public static int obtenerEnteroDeTeclado() {
        int numeroObtenido;

        try {
            numeroObtenido = entradaTeclado.nextInt();
        } catch (InputMismatchException e) {
            numeroObtenido = 0;
        }

        // Limpiamos el canal de entrada del teclado:
        entradaTeclado.nextLine();

        return numeroObtenido;
    }
}
