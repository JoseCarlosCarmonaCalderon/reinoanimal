package es.cifpcarlosiii.ed1damdist.tarea4;
/**
 * Clase que representa un animal del reino animal.
 * @author Jose Carlos
 * @version 1.1
 */
public class Animal {
    /**
     * Constructor que inicializa el nombre del animal.
     * @param nombre {String} sirve para mostrar el nombre del animal
     */
    public Animal(String nombre) {
        this.nombre = nombre;
    }

    private String nombre;
    /**
     * Método que representa la acción de comer de un animal.
     */
    void comer() {
        System.out.println("Necesita comer diarimente para sobrevivir");
    }
    /**
     * Método que representa la acción de dormir de un animal.
     */
    void dormir() {
        System.out.println("Dormir es indispensable para descansar");
    }
    /**
     * Método que representa la acción de reprodución de un animal.
     */
    void reproducir() {
        System.out.println("Originar nuevos seres vivos");
    }
    /**
     * Método que representa la acción de relación de un animal.
     * @param a {Animal} sirve para mostrar al animal con el que se relaciona
     */
    void relacionar(Animal a) {
        System.out.println("Con el animal: " + a.getNombre());
    }
    /**
     * Devuelve el nombre del animal en formato texto.
     * @return {String} devuelve el nombre del animal
     */
    String ToString() {
        return this.getNombre();
    }
    /**
     * Obtiene el nombre del animal.
     * @return {String} devuelve el nombre del animal
     */
    public String getNombre() {
        return nombre;
    }
    /**
     * Establece el nombre del animal.
     * @param nombre {String} pone un nuevo nombre al animal
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
