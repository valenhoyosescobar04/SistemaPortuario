package cue.edu.co;

/**
 * Clase PilaContenedores
 * Implementación de Stack usando nodos enlazados
 * Política LIFO (Last In, First Out)
 */
class PilaContenedores {
    private Nodo top;
    private int tamaño;

    /**
     * Constructor de PilaContenedores
     * Inicializa una pila vacía
     */
    public PilaContenedores() {
        this.top = null;
        this.tamaño = 0;
    }

    /**
     * Método push - Apila un contenedor en la cima
     * Complejidad: O(1)
     * @param contenedor Contenedor a apilar
     */
    public void push(Contenedor contenedor) {
        Nodo nuevoNodo = new Nodo(contenedor);
        nuevoNodo.siguiente = top;
        top = nuevoNodo;
        tamaño++;
        System.out.println("Apilado: " + contenedor.getId());
    }

    /**
     * Método pop - Desapila el contenedor en la cima
     * Complejidad: O(1)
     * @return Contenedor removido o null si está vacía
     */
    public Contenedor pop() {
        if (isEmpty()) {
            System.out.println("Error: La pila está vacía, no se puede desapilar.");
            return null;
        }

        Contenedor contenedorRemovido = top.contenedor;
        top = top.siguiente;
        tamaño--;
        System.out.println("Desapilado: " + contenedorRemovido.getId());
        return contenedorRemovido;
    }

    /**
     * Método peek - Consulta el contenedor en la cima sin removerlo
     * Complejidad: O(1)
     * @return Contenedor en la cima o null si está vacía
     */
    public Contenedor peek() {
        if (isEmpty()) {
            System.out.println("La pila está vacía.");
            return null;
        }
        return top.contenedor;
    }

    /**
     * Método isEmpty - Verifica si la pila está vacía
     * Complejidad: O(1)
     * @return true si está vacía, false en caso contrario
     */
    public boolean isEmpty() {
        return top == null;
    }

    /**
     * Método getTamaño - Obtiene el número de elementos en la pila
     * Complejidad: O(1)
     * @return Cantidad de contenedores en la pila
     */
    public int getTamaño() {
        return tamaño;
    }

    /**
     * Método mostrarPila - Muestra todos los contenedores de arriba hacia abajo
     * Complejidad: O(n)
     */
    public void mostrarPila() {
        if (isEmpty()) {
            System.out.println("La columna está vacía.");
            return;
        }

        System.out.println("\nESTADO ACTUAL DE LA COLUMNA (Arriba -> Abajo):");
        System.out.println("=".repeat(50));

        Nodo actual = top;
        int posicion = 1;
        while (actual != null) {
            System.out.println(posicion + ". " + actual.contenedor);
            actual = actual.siguiente;
            posicion++;
        }
        System.out.println("=".repeat(50));
        System.out.println("Total de contenedores: " + tamaño + "\n");
    }
}