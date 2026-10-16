package unidad01;

/**
 * <ul>
 *     <li>Los <strong>comentarios</strong> nos permite relatar aspectos de nuestro código que podrían ser confusos y que sirven para que
 *     otro programador (incluido nuestro yo futuro) entienda el porqué se hace así.</li>
 *     <li>Con esa cosa rara <strong>System.out.println</strong> podemos mostrar información por pantalla (consola).</li>
 *     <li>Tenemos un ejemplo de <strong>variables</strong> con las que podemos guardar piezas de información.</li>
 *     <li>Conjugamos todo lo anterior para hacer nuestro primer programa básico.</li>
 * </ul>
 * @author Diego Gay Sáez
 */
public class _00_AComenzamos {
    public static void main(String[] args) {
        // esto es un comentario

        /*
        Esto es otro comentario de varias líneas y puedo
        seguir así hasta quedarme sin pantalla
        */

        // La siguiente línea muestre el texto entre comillas en la consola:
        System.out.println("Hola, clase!!!");

        // La siguiente línea declara una variable double donde se guarda un número aleatorio entre 0 (incluido) y 1 (no incluido):
        double numeroAleatorio = Math.random();

        // La siguiente línea muestra por consola el valor de dicho número:
        System.out.println("numeroAleatorio = " + numeroAleatorio);

        // La siguiente línea muestra por consola el valor de un número aleatorio entre 0 (incluido) y 10 (incluido):
        System.out.println("Número aleatorio final = " + (int)(numeroAleatorio * 11));
    }
}
