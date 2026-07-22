package unidad03.ejemplo01_lampara;

/**
 * <p>
 *     Vamos a jugar con objetos de la clase Lampara.
 *     <br>
 *     Con el objeto lampara1 vemos cómo acceder y modificar los valores de las propiedades de dicha lámpara y
 *     cómo podemos encender y apagar dicha lámpara lanzando los métodos correspondientes.
 * </p>
 * <p>
 *     Con lampara2, en cambio, lo hacemos de forma parecida al mundo real: pulsamos el interruptor.
 *     <br>
 *     Si se dan todas las condiciones necesarias, la lámpara se encenderá y apagará al pulsar el interruptor ya que,
 *     en realidad, no encendemos o apagamos una lámpara. Le damos al interruptor y, <strong>en base al estado de la
 *     lámpara</strong>, ésta se enciende o no.
 * </p>
 * @see Lampara
 * @author Diego Gay Sáez
 * @todo Prueba a poner como private los métodos encender() y apagar() y rehaz el código. De esa forma sólo se podrá
 * encender o apagar pulsando el interruptor.
 */
public class MainLampara {

    public static void main(String[] args) {
        Lampara lampara1 = new Lampara();
        System.out.println(lampara1);
        
//        lampara1.marca = "Ikea";    //falla porque marca es private
        lampara1.enchufada = true;
        lampara1.interruptor = true;
        
//        System.out.println("marca = " + lampara1.marca);    //falla porque marca es private
        System.out.println("tieneBombilla = " + lampara1.tieneBombilla);
        System.out.println("enchufada = " + lampara1.enchufada);
        System.out.println("interruptor = " + lampara1.interruptor);
        
        lampara1.encender();
        lampara1.apagar();
        
        System.out.println("-------------------------------");
        
        Lampara lampara2 = new Lampara();
        lampara2.enchufada = true;
        lampara2.pulsarInterruptor();
        lampara2.pulsarInterruptor();
        lampara2.pulsarInterruptor();
        lampara2.pulsarInterruptor();
        
//        System.out.println("marca = " + lampara2.marca);
//        System.out.println("tieneBombilla = " + lampara2.tieneBombilla);
//        System.out.println("enchufada = " + lampara2.enchufada);
//        System.out.println("interruptor = " + lampara2.interruptor);
    }    
}
