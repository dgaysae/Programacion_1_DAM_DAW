package unidad03.ejercicios;

import unidad03.ejemplo02_persona.Persona;


/**
 * Vamos a ver el comportamiento de algunas propiedades
 * de la clase {@link Persona} según su modificador de
 * acceso (public o protected) cuando intentamos usarlos
 * en otro paquete distinto.
 *
 * Para ello necesitamos importar primero la clase {@link Persona},
 * tal y como se muestra en el import de arriba.
 *
 * @author Diego Gay Sáez
 */
public class MainProtected {
    public static void main(String[] args) {
        /*
         El atributo ESTATURA_DEFAULT es público. Esto permite
         que podamos verlo desde cualquier parte de nuestro
         proyecto.
        */
        System.out.println(Persona.ESTATURA_DEFAULT);

        /*
         El atributo EDAD_DEFAULT está protegido (protected)
         y solo podría verse en si este main estuviese en el
         mismo paquete.
        */
        // System.out.println(Persona.EDAD_DEFAULT);
    }
    
}
