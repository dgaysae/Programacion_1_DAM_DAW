package unidad03.ejercicios.restaurante;

public class MainRestaurante {
    public static void main(String[] args) {
        int docenasHuevos = 34;
        int kgChorizo = 45;
        Restaurante restaurante1 = new Restaurante(docenasHuevos, kgChorizo);

        System.out.println("Acabamos de abrir las puertas del restaurante Anselmo.");
        System.out.println("Su plato principal es el de ¡huevos con chorizo!");

        System.out.println();
        System.out.printf("""
                En su despensa dispone de:
                - %d docenas de huevos
                - %d kg de chorizo
                """, docenasHuevos, kgChorizo);
        System.out.printf("Con estas existencias, el restaurante está %ncapacitado para ofrecer %d platos de huevos con chorizo %n", restaurante1.getNumPlatos());

        System.out.println();
        kgChorizo = 29;
        docenasHuevos = 66;
        restaurante1.addChorizos(kgChorizo);
        restaurante1.addHuevos(docenasHuevos);
        System.out.printf("Si añadimos %d kg de chorizo y %d docenas de huevos a la despensa, %nla oferta podría ampliarse a ¡¡%d platos de huevo con chorizo!! %n",
                kgChorizo, docenasHuevos, restaurante1.getNumPlatos());

        System.out.println();
        kgChorizo = -78;
        docenasHuevos = -566;
        restaurante1.addChorizos(kgChorizo);
        restaurante1.addHuevos(docenasHuevos);
        System.out.println("En el último pedido intentaron colarnos material de baja calidad");
        System.out.printf("Intentarón vendernos %d kg de chorizo y %d docenas de huevos a la despensa, %npero lo rechazamos, así que seguimos ofertando ¡¡%d platos de huevo con chorizo!! %n",
                kgChorizo, docenasHuevos, restaurante1.getNumPlatos());

    }
}
