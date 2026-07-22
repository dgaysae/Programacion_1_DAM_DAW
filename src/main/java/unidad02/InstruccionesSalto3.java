package unidad02;

/**
 * <p>
 *     Cualquier estructura (bucles o condicionales) puede interrumpirse usando una instrucción de salto.
 *     <br>
 *     En este caso vemos la instrucción return, que usaremos en distintos sitios (principalmente en funciones), pero
 *     en todos los casos provocará que finalicemos el bloque de código en el que se encuentre.
 * </p>
 * @author Diego Gay Sáez
 */
public class InstruccionesSalto3 {

    public static void main(String[] args) {

        InstruccionesSalto3 instr = new InstruccionesSalto3();
        System.out.println("División 1: ");
        instr.division1(0, 0);

        System.out.println("División 2: ");
        System.out.println(instr.division2(5, 3));

    }

    /**
     * Lo primero que se hace es comprobar que el divisor sea 0. De ser así, se finaliza la función.
     * Esto se conoce como cláusula guardián y, de cumplirse, finaliza la función usando la instrucción de salto
     * return. Al hacerlo, sale de la función sin que se ejecute el resto del código.
     * @param dividendo Dividendo de la operación.
     * @param divisor Divisor de la operación.
     */
    public static void division1(double dividendo, double divisor) {
        if (divisor == 0) {
            System.out.println("ERROR! División por 0");
            return;  // la función finaliza aquí
        }

        double resultado = 0;
        if (divisor != 0) {
            resultado = dividendo / divisor;
        }

        System.out.println(dividendo + " / " + divisor + " = " + resultado);
        // Si lo hacemos con printf:
//        System.out.printf("%d / %d = %d %n", dividendo, divisor, resultado);
    }

    /**
     * En este caso la instrucción de salto return se usa para devolver el valor de resultante.
     * @param dividendo Dividendo de la operación.
     * @param divisor Divisor de la operación.
     * @return Cociente resultante.
     */
    public static double division2(double dividendo, double divisor) {
        double resultado = 0;
        if (divisor != 0) {
            resultado = dividendo / divisor;
        }

        return resultado;
    }
}
