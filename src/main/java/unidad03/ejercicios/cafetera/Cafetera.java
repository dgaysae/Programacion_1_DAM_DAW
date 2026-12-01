package unidad03.ejercicios.cafetera;

/**
 * Representamos aquí cómo van a ser los objetos de tipo Cafetera.
 *
 * @author Diego Gay Sáez
 */
public class Cafetera {
    /**
     * Valor por defecto de un depósito estándar.
     */
    private static final int CAPACIDAD_MINIMA = 350;

    /**
     * Marca de la cafetera.
     */
    private String marca;

    /**
     * Indica la capacidad del depósito. Cuánta agua le cabe.
     */
    private int capacidadDepositoAgua;

    /**
     * Representa la cantidad de agua que hay en el depósito.
     */
    private int cantidadAguaDeposito = 0;

    /**
     * Indica si se ha puesto café en el filtro.
     */
    private boolean hayCafe = false;

    /**
     * Se comprueba si hay posos, café usado ya.
     */
    private boolean hayPosos = false;


    public Cafetera(String marca, int capacidadDepositoAgua) {
        if (marca == null){
            this.marca = "MarcaBlanca";
        }
        this.capacidadDepositoAgua = capacidadDepositoAgua;
    }

    /**
     * Crea una cafetera con la capacidad mínima estándar.
     * Se reutiliza el constructor anterior. Así no se repite código y se usa la misma
     * lógica del anterior.
     * @param marca
     */
    public Cafetera(String marca) {
        this(marca, CAPACIDAD_MINIMA);
    }
    
    public String getMarca() {
        return marca;
    }
    
    public int getCapacidadDepositoAgua() {
        return capacidadDepositoAgua;
    }
    
    public int getCantidadAguaDeposito() {
        return cantidadAguaDeposito;
    }
    
    public boolean hayCafe() {
        return hayCafe;
    }

    /**
     * Indica si hay café usado (posos) en el filtro.
     * @return
     */
    public boolean hayPosos() {
        return hayPosos;
    }

    /**
     * Establece el volumen o capacidad del depósito de la cafetera.
     * Es como si le cambiáramos el depósito por otro de distinto tamaño. Pero debe tener,
     * como mínimo, la capacidad mínima estándar o de lo contrario no se hará el cambio.
     *
     * @param nuevaCapacidad Capacidad del nuevo depósito.
     */
    public void setCapacidadDepositoAgua(int nuevaCapacidad) {
        if (nuevaCapacidad >= CAPACIDAD_MINIMA){
            System.out.println("Se ha cambiado el depósito de la cafetera.");
            System.out.print("Tenía una capacidad de " + capacidadDepositoAgua + " ml");
            capacidadDepositoAgua = nuevaCapacidad;
            System.out.println(" y ahora tiene una nueva capacidad de " + capacidadDepositoAgua + " ml");
        }
        else {
            System.out.printf("ERROR! La capacidad mínima es de %d ml %n",
                    CAPACIDAD_MINIMA);
            System.out.println("No se ha cambiado el depósito.");
        }
    }

    /**
     * Añade agua al depósito de la cafetera. Este método realmente es un setter, que permite
     * introducir tanta agua como quepa en el depósito. Si se intenta introducir más de l
     * que cabe, se queda con la cantidad justa del depósito.
     *
     * @param cantidadAgua
     */
    public void aniadirAgua(int cantidadAgua) {
        cantidadAguaDeposito += cantidadAgua;
        if (cantidadAguaDeposito > capacidadDepositoAgua) {
            cantidadAguaDeposito = capacidadDepositoAgua;
        }
    }
    
    public void limpiarDepositoCafe() {
        if (hayPosos()) {
            hayPosos = false;
        }
        else {
            System.out.println("No hay posos en la cazoleta");
        }
    }

    /**
     * Este método añade el café (hayCafe se pone a true) solo si no hay café (sin usar) ni posos (café usado).
     */
    public void ponerCafe() {
        if (!hayCafe && !hayPosos) {
            hayCafe = true;
        }
    }
    
    public void hacerCafe() {
        boolean aguaSuficiente = cantidadAguaDeposito >= CAPACIDAD_MINIMA;
        
        if (aguaSuficiente && hayCafe) {
            System.out.println("Café en marcha...");
            hayCafe = false;
            hayPosos = true;
            cantidadAguaDeposito = 0;
        }
        else{
            if (!aguaSuficiente) System.out.println("No hay suficiente agua");
            if (!hayCafe) System.out.println("No hay café");
            //System.out.println("Debe tener una cantidad mínima de agua y café.");
        }
    }
    
}
