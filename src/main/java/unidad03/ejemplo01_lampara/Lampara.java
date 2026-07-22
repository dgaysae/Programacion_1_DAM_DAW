package unidad03.ejemplo01_lampara;

/**
 * <p>
 *     Ejemplo del diseño de una clase. En este caso, una abstracción básica de una lámpara.
 * </p>
 * <p>
 *     Una lámpara tiene algunas cualidades como un interruptor, una bombilla (si la tiene y no está fundida) y funciona
 *     si está enchufada. También tendremos en cuenta la marca de la lámpara. Todo esto lo representamos en sus
 *     <strong>propiedades</strong>.
 * </p>
 * <p>
 *     Recordemos que:
 *     <ul>
 *         <li>El valor de <strong>las propiedades</strong> indica el <strong>estado de un objeto</strong>.</li>
 *         <li>Las funciones de la clase o <strong>métodos</strong> indican el <strong>comportamiento del objeto y pueden cambiar dicho estado</strong>.</li>
 *     </ul>
 * </p>
 * @author Diego Gay Sáez
 */
public class Lampara {
    boolean interruptor = false;
    boolean tieneBombilla = true;
    private String marca = "";
    boolean enchufada = false;

    /**
     * Al pulsar el interruptor la lámpara se encenderá si está apagada o viceversa.
     * Para encender una lámpara debe:
     * <ol>
     *     <li>Tener el interruptor en ON (en nuestro caso, interruptor = true).</li>
     *     <li>Debe haber una bombilla.</li>
     *     <li>La lámpara debe estar enchufada.</li>
     * </ol>
     * Si una de estas tres condiciones no se cumple, la lámpara no se encenderá.
     */
    public void pulsarInterruptor() {
        interruptor = !interruptor;  // toma el valor contrario al que tenía
        if (interruptor && tieneBombilla && enchufada) {
            encender();
        } else {
            apagar();
        }
    }

    /**
     * Representamos que la lámpara está encendida simplemente mostrando un mensaje por consola.
     */
    public void encender() {
        System.out.printf("Lámpara %s encendida \n", marca);
    }

    /**
     * Representamos que la lámpara está apagada simplemente mostrando un mensaje por consola.
     */
    public void apagar() {
        System.out.printf("Lámpara %s apagada \n", marca);
    }
}
