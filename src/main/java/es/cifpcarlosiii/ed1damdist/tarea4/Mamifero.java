package es.cifpcarlosiii.ed1damdist.tarea4;

/**
 * Clase que representa a un mamifero, que es un tipo de animal
 * @author Jose Carlos
 * @version 1.1
 */
public class Mamifero extends Animal {
    /**
     * Constructor que inicializa el nombre del mamífero
     * @param nombre {String} almacena el nombre del mamífero
     */
    public Mamifero(String nombre) {
        super(nombre);
    }

    /**
     * Método que representa la accion de reproduccion del amifero
     */
    @Override
    void reproducir() {
        System.out.println("La reproduccion es vivipara");
    }

    /**
     * Metodo que representa la accion de relacion del mamífero con otro animal
     * @param m {Animal} sirve para mostrar al animal con el que se relaciona
     */
    @Override
    void relacionar(Animal m) {
        System.out.println("Con el mamifero: " + m.ToString());
    }
}
