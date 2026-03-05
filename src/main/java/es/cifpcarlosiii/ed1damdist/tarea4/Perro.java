package es.cifpcarlosiii.ed1damdist.tarea4;

/**
 * Clase que representa a un perro, que es un tipo de mamífero
 * @author Jose Carlos
 * @version 1.1
 */
public class Perro extends Mamifero {
    /**
     * Constructor que inicializa el nombre del perro
     * @param nombre {String} almacena el nombre del perro
     */
    public Perro(String nombre) {
        super(nombre);
    }

    /**
     * Método que representa la acción de dormir del perro
     */
    @Override
    void dormir() {
        System.out.println("El perro debe dormir en funcion del ejericio que realiza");
    }

    /**
     * Método que representa la acción de ladrar del perro
     */
    void ladrar() {
        System.out.println("Es una labor social de guarda");
    }

    /**
     * Método que representa la acción de gruñir del perro
     */
    void gruñir() {
        System.out.println("Es un sonido ronco y sostenido");
    }

    /**
     * Método que representa la acción de relación con otro animal
     * @param p {Animal} sirve para mostrar al animal con el que se relaciona el perro
     */
    @Override
    void relacionar(Animal p) {
        System.out.println("Con el perro: " + p.ToString());
    }

}
