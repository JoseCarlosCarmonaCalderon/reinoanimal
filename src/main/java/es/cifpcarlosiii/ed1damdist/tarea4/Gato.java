package es.cifpcarlosiii.ed1damdist.tarea4;

/**
 * Clase que representa a un gato, que es un tipo de mamífero.
 * @author Jose Carlos
 * @version 1.1
 */
public class Gato extends Mamifero {
    /**
     * Constructor que inicicializa el nombre del gato.
     * @param nombre {String} sirve para almacenar el nombre del gato.
     */
    public Gato(String nombre) {
        super(nombre);
    }

    private int pelos;

    /**
     * Metodo que representa la accion de dormir del gato
     */
    @Override
    void dormir() {
        System.out.println("El gato se pasa todo el día durmiendo");
    }
    /**
     * Metodo que representa la accion de maullar del gato.
     */
    void maullar() {
        System.out.println("Es lo que hacen los gatos");
    }

    /**
     * Metodo que representa la relacion del gato con otro animal
     * @param p {Animal} sirve para mostrar al animal con el que se relaciona
     */
    @Override
    void relacionar(Animal p) {
        System.out.println("Con el gato: " + p.ToString());
    }

    /**
     * Metodo que devuelve la cantidad de pelos que tiene el gato
     * @return {int} devuelve el numero de pelos del gato
     */
    public int getPelos() {
        return pelos;
    }

    /**
     * Metodo que establece un nuevo numero de pelos del gato
     * @param pelos {int} pone un nuevo numero de pelos al gato
     */
    public void setPelos(int pelos) {
        this.pelos = pelos;
    }
}
