package unidad03.ejercicios.cafetera;

/**
 * Veamos cómo se comporta la {@link Cafetera} al cambiar su depósito de agua y añadir
 * agua, comprobando que si nos pasamos en la cantidad, el agua que queda en la cafetera
 * es la que cabe en el depósito.
 *
 * Puedes hacer cambios en el código para hacer tus propias pruebas.
 *
 * @author Diego Gay Sáez
 */
public class CafeteraMain {
    public static void main(String[] args) {
        Cafetera cafetera1 = new Cafetera("Rowenta");
        System.out.publicrintln("Marca: " + cafetera1.getMarca());
        System.out.println("Capacidad: " + cafetera1.getCapacidadDepositoAgua());

        System.out.println();
        int capacidadDeposito = -25;
        System.out.println("Se intenta establecer una capacidad de depósito no válida: " + capacidadDeposito + " ml");
        cafetera1.setCapacidadDepositoAgua(capacidadDeposito);
        System.out.println("La capacidad que se pone es la establecida por defecto: " + cafetera1.getCapacidadDepositoAgua());

        System.out.println();
        capacidadDeposito = 455;
        System.out.println("Se intenta establecer una capacidad de depósito: " + capacidadDeposito + " ml");
        cafetera1.setCapacidadDepositoAgua(capacidadDeposito);
        System.out.println("Capacidad: " + cafetera1.getCapacidadDepositoAgua());

        System.out.println();
        int cantidadAgua = 1000;
        System.out.println("Se intenta añadir más agua de la que admite el depósito.");
        System.out.println("\tEl depósito tiene una capacidad de " + cafetera1.getCapacidadDepositoAgua() + " ml");
        System.out.println("\tLa cantidad de agua que ya tiene es  " + cafetera1.getCapacidadDepositoAgua() + " ml");
        System.out.println("\tLa cantidad que se quiere añadir es  " + cantidadAgua + " ml");

        System.out.println("Al añadir el agua...");
        cafetera1.aniadirAgua(cantidadAgua);
        System.out.println("La cantidad de agua en la cafetera es: " + cafetera1.getCantidadAguaDeposito());


        System.out.println();
        System.out.println("---------------------------------------------");
        Cafetera cafetera2 = new Cafetera(null);
        System.out.println("Tenemos una segunda cafetera de marca: " + cafetera2.getMarca());
        System.out.println("Capacidad del depósito: " + cafetera2.getCapacidadDepositoAgua());
        System.out.println("Cantidad de agua que tiene ahora mismo: " + cafetera2.getCantidadAguaDeposito());

        System.out.println();
        cantidadAgua = 100;
        System.out.println("Vamos a añadir " + cantidadAgua + " ml.");
        cafetera2.aniadirAgua(cantidadAgua);
        System.out.println("Cantidad de agua que tiene ahora mismo: " + cafetera2.getCantidadAguaDeposito());
        System.out.println("Capacidad del depósito: " + cafetera2.getCapacidadDepositoAgua());

        System.out.println();
        cantidadAgua = 200;
        System.out.println("Vamos a añadir " + cantidadAgua + " ml.");
        cafetera2.aniadirAgua(cantidadAgua);
        System.out.println("Cantidad de agua que tiene ahora mismo: " + cafetera2.getCantidadAguaDeposito());
        System.out.println("Capacidad del depósito: " + cafetera2.getCapacidadDepositoAgua());

        System.out.println();
        cantidadAgua = 200;
        System.out.println("Ahora vamos a añadir " + cantidadAgua + " ml, que no caben en el depósito.");
        cafetera2.aniadirAgua(cantidadAgua);
        System.out.println("Cantidad de agua que tiene ahora mismo: " + cafetera2.getCantidadAguaDeposito());
        System.out.println("Hemos rellenado el depósito hasta su límite. El resto de agua no se usa.");

    }
    
}
