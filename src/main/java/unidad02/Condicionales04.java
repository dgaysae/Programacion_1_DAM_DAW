package unidad02;

/**
 * <p>
 *     Ejemplo práctico de un IF - ELSE con <strong>varias condiciones</strong>.
 *     <br>
 *     Este programa compara una letra dada (guardada en la variable letra) con las distintas vocales (tanto
 *     mayúsculas como minúsculas) e indica por consola si es o no una vocal.
 * </p>
 * @author Diego Gay Sáez
 * @todo Haz cambios para pedir que la letra se introduzca por consola.
 */
public class Condicionales04 {

    public static void main(String[] args) {

        String letra = "a";

        if (letra.equals("a") || letra.equals("A")
                || letra.equals("e") || letra.equals("E")
                || letra.equals("i") || letra.equals("I")
                || letra.equals("o") || letra.equals("O")
                || letra.equals("u") || letra.equals("U")) {
            System.out.println("La letra " + letra + " es una vocal");
        } else {
            System.out.println("La letra " + letra + " NOOOOO es una vocal");
        }

        System.out.println("SWITCH. Versión 1 ------------------------------");
        // Versión 1. Demasiadas opciones:
        switch (letra) {
            case "a":
                System.out.println("La letra " + letra + " es una vocal");
                break;
            case "A":
                System.out.println("La letra " + letra + " es una vocal");
                break;
            case "e":
                System.out.println("La letra " + letra + " es una vocal");
                break;
            case "E":
                System.out.println("La letra " + letra + " es una vocal");
                break;
            case "i":
                System.out.println("La letra " + letra + " es una vocal");
                break;
            case "I":
                System.out.println("La letra " + letra + " es una vocal");
                break;
            case "o":
                System.out.println("La letra " + letra + " es una vocal");
                break;
            case "O":
                System.out.println("La letra " + letra + " es una vocal");
                break;
            case "u":
                System.out.println("La letra " + letra + " es una vocal");
                break;
            case "U":
                System.out.println("La letra " + letra + " es una vocal");
                break;
            default:
                System.out.println("La letra " + letra + " NOOOOO es una vocal");
        }

        System.out.println("SWITCH. Versión 2 ------------------------------");
        // Versión 2. Algo más reducida:
        switch (letra) {
            case "a", "A":
                System.out.println("La letra " + letra + " es una vocal");
                break;
            case "e", "E":
                System.out.println("La letra " + letra + " es una vocal");
                break;
            case "i", "I":
                System.out.println("La letra " + letra + " es una vocal");
                break;
            case "o", "O":
                System.out.println("La letra " + letra + " es una vocal");
                break;
            case "u", "U":
                System.out.println("La letra " + letra + " es una vocal");
                break;
            default:
                System.out.println("La letra " + letra + " NOOOOO es una vocal");
        }

        System.out.println("SWITCH. Versión 3 ------------------------------");
        /*
        Versión 3. Algo mucho más óptima.
        Si nos fijamos en las anteriores, en todas las opciones repetíamos la misma instrucción:

        System.out.println("La letra " + letra + " es una vocal");

        Podemos arreglarlo de la forma siguiente:
        */
        switch (letra) {
            case "a", "e", "i", "o", "u",
                    "A", "E", "I", "O", "U":
                System.out.println("La letra " + letra + " es una vocal");
                break;
            default:
                System.out.println("La letra " + letra + " NOOOOO es una vocal");
        }


        System.out.println("SWITCH. Versión 4 ------------------------------");
        /*
        Versión 4. Y podemos ahorrarnos el break con el nuevo switch:
        */
        switch (letra) {
            case "a", "e", "i", "o", "u",
                 "A", "E", "I", "O", "U" -> System.out.println("La letra " + letra + " es una vocal");
            default -> System.out.println("La letra " + letra + " NOOOOO es una vocal");
        }
    }
}
