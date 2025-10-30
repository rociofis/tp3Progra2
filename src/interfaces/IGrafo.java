// Archivo: interfaces/IGrafo.java
package interfaces;

// 1. La hacemos genérica con <K, V>
public interface IGrafo<K, V> {

    // 2. Definimos los métodos públicos que 'Grafo' implementará

    /**
     * Agrega un nodo al grafo.
     * @param clave La clave única para este nodo (ej: DNI).
     * @param valor El objeto a almacenar en el nodo (ej: Persona).
     */
    void agregarNodo(K clave, V valor);

    /**
     * Agrega una arista (conexión) entre dos nodos usando sus claves.
     * @param origen Clave del nodo de origen.
     * @param destino Clave del nodo de destino.
     */
    void agregarArista(K origen, K destino);

    /**
     * Muestra la matriz de adyacencia del grafo.
     */
    void mostrarMatrizAdyacencia();

    /**
     * Muestra la lista de adyacencia del grafo.
     */
    void mostrarListaAdyacencia();

    /**
     * Realiza un recorrido en anchura (BFS) comenzando desde un nodo.
     * @param inicio Clave del nodo de inicio.
     */
    void bfs(K inicio);

    /**
     * Realiza un recorrido en profundidad (DFS) comenzando desde un nodo.
     * @param inicio Clave del nodo de inicio.
     */
    void dfs(K inicio);
}