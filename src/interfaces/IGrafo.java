// Archivo: interfaces/IGrafo.java
package interfaces;

import java.util.Map;

public interface IGrafo<K, V> {

    void agregarNodo(K clave, V valor);

    void agregarArista(K origen, K destino);

    void mostrarMatrizAdyacencia();

    void mostrarListaAdyacencia();

    void bfs(K inicio);

    void dfs(K inicio);

    Map<K, K> prim(K origen);

    Map<K, Integer> dijkstra(K inicio);
}