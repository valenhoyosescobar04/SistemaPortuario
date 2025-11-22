package cue.edu.co;

/**
 * Clase Nodo
 * Representa un nodo de la estructura enlazada
 */
class Nodo {
    Contenedor contenedor;
    Nodo siguiente;

    /**
     * Constructor de Nodo
     * @param contenedor Objeto Contenedor a almacenar
     */
    public Nodo(Contenedor contenedor) {
        this.contenedor = contenedor;
        this.siguiente = null;
    }
}