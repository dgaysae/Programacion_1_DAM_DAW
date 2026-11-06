package unidad02;



import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * <p>
 *     Aunque se verán con más detenimiento en unidades posteriores, esta es una pequeña introducción de cómo
 *     manejar las excepciones.
 *     <br>
 *     Las excepciones son "situaciones excepcionales" que pueden romper nuestro programa y provocan la parada y
 *     finalización de nuestro programa. El motivo es que Java no tiene claro cómo continuar (o si debe) su ejecución,
 *     ya que si lo hace podría provocar errores mayores que podrían afectar a la propia ejecución, a los ficheros o las
 *     conexiones a bases de datos que la aplicación tenga abiertas, corrompiendo la información y dejándola
 *     inservible.
 * </p>
 * @author Diego Gay Sáez
 */
public class Excepciones {

    public static void main(String[] args) {

        Scanner entradaTeclado = new Scanner(System.in);
        int numero1,
                numero2;
        double division = 0;
        boolean hayErrores = true;

        try {
            System.out.println("Introduce un número: ");
            numero1 = entradaTeclado.nextInt();

            System.out.println("Introduce otro número: ");
            numero2 = entradaTeclado.nextInt();
            division = numero1 / numero2;
            hayErrores = false;
        } catch (ArithmeticException e) {
            System.out.println("ERROR! La operación no se puede realizar.");
            System.out.println("El error es: " + e.getMessage());
            //e.printStackTrace();
        } catch (InputMismatchException e) {
            System.out.println("ERROR! El valor introducido debe ser un número entero.");
            System.out.println("El error es: " + e.getMessage());
            //e.printStackTrace();
        } catch (Exception e) {
            System.out.println("Error genérico!!!!!!!!!!");
        } finally {
            if (!hayErrores) {
                System.out.println("División = " + division);
            }
            else {
                System.out.println("La operación no ha podido realizarse.");
            }
        }
        entradaTeclado.close();
    }

}
