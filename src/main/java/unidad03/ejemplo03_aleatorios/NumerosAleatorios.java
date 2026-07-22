package unidad03.ejemplo03_aleatorios;

import java.util.Locale;

/**
 * <p>
 *     En este ejemplo vamos a ver cómo generar aleatorios de las siguientes formas:
 *     <ul>
 *         <li>Números aleatorios del 0 a un máximo indicado.</li>
 *         <li>Números aleatorios entre un mínimo y un máximo indicados.</li>
 *     </ul>
 * </p>
 * <p>
 *     Más adelante veremos la clase Random, que nos ahorra hacer estos cálculos.
 * </p>
 * @author Diego Gay Sáez
 */
public class NumerosAleatorios {
    
    public static void main(String[] args) {
        int minimo, maximo;

        /*
         Generar un número aleatorio del 0 al 10
         */
        minimo = 0;
        maximo = 10;
        
        double numAleatorio = Math.random() * (maximo + 1);
        System.out.println("numAleatorio = " + numAleatorio);
        
        int aleatorio = (int)(numAleatorio);
        System.out.println("aleatorio = " + aleatorio);
        
        double num = 0.5;
        System.out.println(Math.ceil(num));
        System.out.println(Math.floor(num));
        System.out.println(Math.round(num));
        
        /*
         Generar un número aleatorio entre dos límites:
         */
        minimo = 5;
        maximo = 10;
        
        numAleatorio = Math.random() * (maximo - minimo + 1) + minimo;
        System.out.println("numAleatorio = " + numAleatorio);
        
        aleatorio = (int)(numAleatorio * maximo + 1);
        System.out.println("aleatorio = " + aleatorio);
    }
}
