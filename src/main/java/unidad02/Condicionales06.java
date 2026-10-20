package unidad02;

/**
 * <p>
 * Otros ejemplos.
 * </p>
 *
 * @author Diego Gay Sáez
 * @todo Usa otros bucles (DO-WHILE o FOR) para que el programa funcione exactamente igual.
 * @see Condicionales01
 * @see Condicionales02
 * @see Condicionales03
 */
public class Condicionales06 {

    public static void main(String args[]) {
        // Haz pruebas cambiando los valores iniciales de estas variables:
        boolean daBuenosDias = true;
        byte edad = 32;
        byte puesto = 0;

        // ------------------------------------------------------
        // if --> SI-ENTONCES
        // ------------------------------------------------------
        if (daBuenosDias) {
            System.out.println("Buenos días!!!");
        }

        // ------------------------------------------------------
        // if-else --> SI-ENTONCES-SINO
        // ------------------------------------------------------
        if (edad >= 18) {
            System.out.println("Eres mayor de edad");
        } else {
            System.out.println("Eres MENOR de edad");
        }

        /*
        Vamos a ver si, evaluando la variable puesto, hacemos un código que nos
        indique si un/a deportista se ha clasificado, es decir, está entre los
        tres primeros:
         */
        puesto = 2; // cambia el valor de esta variable para hacer pruebas.
        if (puesto >= 1 && puesto <= 3) {
            System.out.println("Estás clasificada/o!!");
        } else {
            System.out.println("Lo sentimos, pero no has pasado la fase de clasificación. ¡¡Pero no te rindas!!");
        }

        // ------------------------------------------------------
        // if-else if-else
        // ------------------------------------------------------

        /*
        Una estructura condicional "if-else if" SIEMPRE debe llevar un else, de
        forma que se pueda contemplar cualquier situación distinta a las
        que se han evaluado tanto en el "if" como en los "else if"

        Volvamos al ejemplo de la clasificación del deportista.
        En esta ocasión, queremos ser más precisos a la hora de indicar en qué
        posición de la clasificación queda nuestra/o deportista:
        */
        puesto = 2; // cambia el valor de esta variable para hacer pruebas.
        if (puesto == 1) {
            System.out.println("Has quedado en PRIMERA POSICIÓN!!!");
        } else if (puesto == 2) {
            System.out.println("Has quedado en segunda posición! No está nada mal!");
        } else if (puesto == 3) {
            System.out.println("Has quedado en tercera posición.");
        } else {
            System.out.println("Lo sentimos, pero no has pasado la fase de clasificación. ¡¡Pero no te rindas!!");
        }
    }
}
