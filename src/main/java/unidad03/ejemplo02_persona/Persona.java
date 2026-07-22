package unidad03.ejemplo02_persona;

/**
 * <p>
 *     Es posible que después de este ejemplo no vuelvas a ver jamás la clase Persona.
 *     <br>
 *     Es broma. Te vas a hartar...
 * </p>
 * <p>
 *     En este segundo ejemplo hemos añadido a nuestra clase un <strong>CONSTRUCTOR</strong>. Se trata de un método
 *     especial, ya que no devuelve ningún tipo de dato y se lanza cuando hacemos un new de dicho constructor.
 *     <br>
 *     Debe llamarse igual que la clase y es el primer "método" que se ejecuta, para crear un espacio en memoria donde
 *     crear las propiedades (y asignarles un valor) y los métodos.
 * </p>
 * <p>
 *     Como norma general, <strong>las propiedades suelen ser privadas</strong> de forma que:
 *     <ul>
 *         <li>Para cambiar su valor se usan métodos conocidos como <strong>setters</strong>.</li>
 *         <li>Para obtener el valor de las propiedades establecemos métodos llamados <strong>getters</strong>.</li>
 *     </ul>
 * </p>
 * <p>
 *     En este ejemplo vemos <strong>propiedades y métodos estáticos (static)</strong>.
 *     <br>
 *     Los <strong>miembros estáticos</strong> no indican un dato del estado de un objeto Persona en concreto, sino de
 *     <strong>todos los objetos Persona en general</strong>.
 * </p>
 * @author Diego Gay Sáez
 * @todo Crea el método <strong>private filtrarCaracteres(String texto)</strong> que elimine los caracteres de
 * dígitos (0, 1, ..., 9) del texto introducido y devuelve dicho texto sin ellos.
 */
public class Persona {
    
    /*
     *****************************************
     ************** Propiedades **************
     *****************************************
     */

    // Constantes, con los valores por defecto.
    protected static final int EDAD_DEFAULT = 11;
    public static final double ESTATURA_DEFAULT = 1.50;

    // Resto de propiedades
    private static int contadorPersonas = 0;
    private String nombre = "";
    private String apellidos = "";
    private int edad = 0;
    private double altura = 0;
    
    /*
     *****************************************
     ************* Constructores *************
     *****************************************
    */

    /**
     * <p>
     *     Este primer constructor, el que más parámetros tiene, recibe los valores que tomarán sus propiedades.
     *     <br>
     *     Aquí se usa la palabra this para representar al objeto Persona cuando se cree, y de esa forma <strong>se
     *     diferencia this.nombre</strong> (propiedad del objeto) de <strong>nombre</strong> (parámetro formal).
     * </p>
     *
     * @param nombre Valor que se asignará a la propiedad <strong>nombre</strong> del objeto.
     * @param ape Valor que se asignará a la propiedad <strong>apellidos</strong> del objeto.
     * @param edad Valor que se asignará a la propiedad <strong>edad</strong> del objeto.
     * @param altura Valor que se asignará a la propiedad <strong>altura</strong> del objeto.
     */
    public Persona(String nombre,
            String ape,
            int edad,
            double altura) {
        
        this.nombre = nombre;  // this ayuda a diferenciar cuás es la propiedad del objeto del parámetro formal.
        apellidos = ape;  // no se usa this porque el parámetro forma ape no tiene el mismo nombre que la propiedad.
        setEdad(edad);
        setAltura(altura);
        
        contadorPersonas++;
    }

    /**
     * <p>
     *     Este constructor hace lo mismo que el primero, pero no se le indica la edad.
     *     <br>
     *     Si especificamos que la edad por defecto es el valor de la constante EDAD_DEFAULT, podemos llamar al primer
     *     constructor usando la this(...), donde this equivale al nombre del primer constructor y admite sus
     *     parámetros.
     * </p>
     * @param nombre
     * @param ape
     * @param altura
     */
    public Persona(String nombre,
            String ape,
            double altura) {

        // Invocando al primer constructor de esta manera:
        this(nombre, ape, EDAD_DEFAULT, altura);

        // Evitamos tener que repetir su código:
/*
        this.nombre = nombre;
        apellidos = ape;
        edad = EDAD_MINIMA;
        setAltura(altura);
*/
    }

    /**
     * En este constructor queremos hacer lo mismo que en los anteriores o, en resumen, lo que en el primero pero
     * asumiendo los valores de edad y estatura por defecto que hemos indicado en las constantes EDAD_DEFAULT
     * y ESTATURA_DEFAULT.
     * @param nombre
     * @param apellidos
     */
    public Persona(String nombre, String apellidos) {
        this(nombre, apellidos, ESTATURA_DEFAULT);
    }
    
    /*
     *****************************************
     **************** Getters ****************
     *****************************************
     *
     * Los <strong>getters</strong> devuelven el valor de las propiedades del objeto.
     * Es decir, nos sirven para conocer el estado del objeto.
     */
    public String getNombre() {
        return nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public int getEdad() {
        return edad;
    }

    public double getAltura() {
        return altura;
    }

    public int getContadorPersonas() {
        return contadorPersonas;
    }

    /*
     *****************************************
     **************** Setters ****************
     *****************************************
     *
     * Los <strong>setters</strong> son la puerta de entrada al estado de nuestros objetos, por lo que es <strong>deben
     * tener las validaciones necesarias</strong> para que nuestro objeto no llegue a estados imposibles o poco
     * recomendables. Por ejemplo, una edad negativa o un peso o altura imposibles.
     */

    /**
     * Establece el valor de la propiedad nombre del objeto.
     * A priori no se valida nada. Se admite cualquier nombre.
     * @param nombre Nuevo valor a asignar a la propiedad <strong>nombre</strong>.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     /**
     * Establece el valor de la propiedad <strong>apellidos</strong> del objeto.
     * A priori no se valida nada. Se admite cualquier nombre.
     * @param apellidos Nuevo valor a asignar a la propiedad <strong>apellidos</strong>.
     */
    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    /**
     * Establece el valor de la propiedad <strong>edad</strong> del objeto.
     * En este caso vemos cómo se valida si el valor introducido, como mínimo, el valor por defecto que hemos establecido
     * para nuestro objeto. Si no es así, establecemos para el objeto la edad por defecto.
     * @param edad Nuevo valor a asignar a la propiedad <strong>edad</strong>.
     */
    public void setEdad(int edad) {
        if (edad < EDAD_DEFAULT){
            this.edad = EDAD_DEFAULT;
        }
        else{
            this.edad = edad;
        }

        //La siguiente expresión es equivalente, usando el operador ternario ? :
        //this.edad = (edad < 0) ? 0 : edad;

    }

    /**
     * <p>
     *     Establece el valor de la propiedad <strong>altura</strong> del objeto.
     *     <br>
     *     En este caso vemos cómo se valida si el valor introducido es positivo. Si no lo es así, establecemos para
     *     el objeto la altura por defecto.
     * </p>
     * <p>
     *     En esta ocasión usamos el <strong>operador ternario</strong> en lugar del if-else.
     * </p>
     * @param altura Nuevo valor a asignar a la propiedad <strong>altura</strong>.
     */
    public void setAltura(double altura) {
        this.altura = (altura < 0) ? ESTATURA_DEFAULT : altura;
    }

    // Resto de métodos
    /*
     *****************************************
     **************** Métodos ****************
     *****************************************
     */

    /**
     * Muestra por pantalla un saludo de la persona.
     * Este método es estático (static), por lo que se podrán usar propiedades en
     * él solo si son también estáticas.
     */
    public static void saludar() {
        System.out.println("Hola!!");

        // La siguiente línea dará error, porque nombre no es una propiedad estática.
//        System.out.println("Hola!! Soy " + this.nombre);
    }

    /**
     * Muestra por pantalla cómo se presenta la persona, indicando su nombre.
     */
    public void presentarse() {
        System.out.println("Me llamo " + this.nombre);
    }
}
