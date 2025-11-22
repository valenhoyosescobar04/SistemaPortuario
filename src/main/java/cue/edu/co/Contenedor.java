package cue.edu.co;

/**
 * Sistema de Gestión de Contenedores en Puerto Marítimo
 * Implementación de estructura de datos Stack (Pila) usando nodos enlazados
 *
 */

/**
 * Clase Contenedor
 * Representa un contenedor marítimo con sus atributos principales
 */
class Contenedor {
    private String id;
    private String tipo;
    private double peso;
    private String destino;

    /**
     * Constructor de Contenedor
     * @param id Identificador único del contenedor
     * @param tipo Tipo de contenedor (Refrigerado, Seco, Frágil)
     * @param peso Peso del contenedor en toneladas
     * @param destino Ciudad de destino
     */
    public Contenedor(String id, String tipo, double peso, String destino) {
        this.id = id;
        this.tipo = tipo;
        this.peso = peso;
        this.destino = destino;
    }

    public String getId() {
        return id;
    }

    @Override
    public String toString() {
        return String.format("Contenedor{ID: %s, Tipo: %s, Peso: %.2fTn, Destino: %s}",
                id, tipo, peso, destino);
    }
}