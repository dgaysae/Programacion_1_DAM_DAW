package unidad02;

/**
 * <p>
 *     En este código vemos la ventaja de usar la estructura iterativa (los bucles de aquí en adelante)
 *     frente a la estructura secuencial.<br>
 *     Vemos la importancia de usar <strong>contadores</strong> y <strong>acumuladores</strong>.
 * </p>
 * @author Diego Gay Sáez
 * @todo Haz bucles que cuenten hacia atrás, y con distintos decrementos (1, 2, etc.)
 */
public class BuclesFor {
    public static void main(String[] args) {
        int cont = 0;
        int incrementoUno = 1;
        int incrementoDos = 2;

        // Estructura secuencial --------------------------
        // Incremento de 1 en 1
        System.out.println(cont);
        cont = cont + incrementoUno;
        System.out.println(cont);
        cont = cont + incrementoUno;
        System.out.println(cont);
        cont += incrementoUno;
        System.out.println(cont);
        cont += incrementoUno;
        System.out.println(cont);
        cont++;
        System.out.println(cont);
        
        System.out.println("-----------------");
        // Estructura secuencial --------------------------
        // Incremento de 2 en 2
        cont = 0;
        System.out.println(cont);
        cont = cont + incrementoDos;
        System.out.println(cont);
        cont = cont + incrementoDos;
        System.out.println(cont);
        cont += incrementoDos;
        System.out.println(cont);
        cont += incrementoDos;
        System.out.println(cont);

        // Bucles --------------------------
        // Incremento de 1 en 1
        System.out.println("EJEMPLOS DE INCREMENTO 1 -------------------");
        for (int contador = 0; contador <= 10; contador++) {
            System.out.printf("%d \n", contador);
        }
        System.out.println("-----------------");

        for (int contador = 0;
                (contador <= 10) && (contador != 7);
                contador++) {
            System.out.printf("%d \n", contador);
        }

        System.out.println("-----------------");

        // Bucles --------------------------
        // Incremento de 2 en 2

        System.out.println("EJEMPLOS DE INCREMENTO 2 -------------------");
        int sumaPares = 0;
        for(int contador = 2; contador <= 10; contador += 2) {
            System.out.println("contador = " + contador);
            sumaPares += contador;
            System.out.println("sumaPares = " + sumaPares);
        }
    }
/*
contador    acumulador
1           1
2           1 + 2 = 3
3           3 + 3 = 6
4           6 + 4 = 10
5
6
*/
}
