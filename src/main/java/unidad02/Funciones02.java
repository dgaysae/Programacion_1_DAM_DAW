package unidad02;

/**
 * <p>
 *     Ejemplos de funciones con operaciones aritméticas.
 * </p>
 * @author Diego Gay Sáez
 */
public class Funciones02 {
    
    public static void main(String[] args) {
        double resultado = 0;
        int num1 = 9;
        int num2 = 4;
        int result = 0;
        
        double dividendo = 9;
        double divisor = 3;
        
        System.out.printf("Los sumandos son %d y %d %n", num1, num2);
        result = suma(num1, num2);
        System.out.printf("%d + %d = %d %n", num1, num2, result);
        
//        resultado = division(dividendo, divisor);
//        System.out.printf("%.2f / %.2f = %.2f \n",
//                num1,
//                num2,
//                resultado);
//        
//        dividendo = 6;
//        divisor = 2;
//        resultado = division(dividendo, divisor);
//        System.out.printf("División 2: %.2f / %.2f = %.2f \n",
//                num1,
//                num2,
//                resultado);
    }

    /**
     * Función que admite dos valores enteros (tipo int) y devuelve la suma de ambos.
     * @param num1 Primero sumando.
     * @param num2 Segundo sumando.
     * @return Suma de ambos
     */
    public static int suma(int num1, int num2) {
        num1 = 10;
        num2 = 20;

        return num1 + num2;
    }

    /**
     * Función que admite dos valores con decimales (tipo double) y devuelve el resultado de divir el primero entre
     * el segundo.
     * @param dividendo Dividendo de la operación.
     * @param divisor Divisor de la operación.
     * @return Cociente resultante.
     */
    public static double division(double dividendo, double divisor) {
        double resultado = 0;
        if (divisor != 0) {
            resultado = dividendo / divisor;
        }
        
        return resultado;
    }
}
