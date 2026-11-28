package unidad03.ejercicios.restaurante;

/**
 * Este es uno de los ejericios de la relación
 * @author Diego Gay Sáez
 */
public class Restaurante {
    private int huevos;
    private double kgChorizo;
    
    private static final int HUEVOS_POR_PLATO = 2;
    private static final int CHORIZO_POR_PLATO = 200;   // ¿DOUBLE MEJOR?
    private static final int HUEVOS_POR_DOCENA = 12;
    private static final int GR_POR_KG = 1000;

    /**
     * Crea el restaurante y abastece su alacena con las docenas de huevos y los kg de chorizo
     * introducidos como argumentos.
     * Usa los métodos addHuevos y addChorizos para cerciorarse de introducir las cantidades
     * correctas de materia prima. De esa forma, NO SE REPITE CÓDIGO. Se reutiliza el existente.
     * @param docenas
     * @param kgChorizo
     */
    public Restaurante(int docenas, double kgChorizo) {
        addHuevos(docenas);
        addChorizos(kgChorizo);
    }

    /**
     /**
     * <p>
     *     Añade las docenas de huevos introducidas como argumento, SOLO SI NO SON NEGATIVAS.<br>
     *     En caso contrario, no se admitirán.
     * </p>
     *
     * @param docenas Docenas de huevos que pasarán a la alacena del restaurante.
     */
    public void addHuevos(int docenas) {
        huevos += (docenas > 0)
                ? docenas * HUEVOS_POR_DOCENA
                : 0;
    }

    /**
     * <p>
     *     Añade los kg de chorizo introducidos, SOLO SI NO SON NEGATIVOS.<br>
     *     En caso contrario, no se admitirán.
     * </p>
     *
     * @param kgChorizo Kg de chorizo que el restaurante va a meter en su despensa.
     */
    public void addChorizos(double kgChorizo) {
        if (kgChorizo > 0) {
            this.kgChorizo += kgChorizo;
        }
    }
    
    public int getNumPlatos() {
        int huevosPorPlato = huevos / HUEVOS_POR_PLATO;
        double gramosChorizoPorPlato = (kgChorizo * GR_POR_KG) / CHORIZO_POR_PLATO;
        
        if (huevosPorPlato > gramosChorizoPorPlato)
            return (int)gramosChorizoPorPlato;
        else
            return huevosPorPlato;
    }
}
