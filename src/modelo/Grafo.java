// Archivo: modelo/Grafo.java
/*package modelo;

import java.util.*;
import interfaces.IGrafo;
import interfaces.INodo;

public class Grafo<K, V> implements IGrafo<K, V> {

    // El mapa usa la Clave K para encontrar el Nodo que contiene el Valor V
    private Map<K, INodo<V>> nodos = new HashMap<>();

    public void agregarNodo(K clave, V valor) {
        if (!nodos.containsKey(clave)) {
            nodos.put(clave, new Nodo<>(valor));
        }
    }

    public void agregarArista(K origen, K destino) {
        if (nodos.containsKey(origen) && nodos.containsKey(destino)) {
            INodo<V> nodoOrigen = nodos.get(origen);
            INodo<V> nodoDestino = nodos.get(destino);

            nodoOrigen.agregarVecino(nodoDestino);
            nodoDestino.agregarVecino(nodoOrigen);
        }
    }


    // Recorrido en anchura (BFS)
    public void bfs(K inicio) {
        if (!nodos.containsKey(inicio)) return;

        // Este Set<V> (un Set<Persona>) es el que usa equals/hashCode
        Set<V> visitados = new HashSet<>();
        Queue<INodo<V>> cola = new LinkedList<>();

        INodo<V> nodoInicio = nodos.get(inicio);
        cola.add(nodoInicio);
        visitados.add(nodoInicio.getValor()); // Aca usa .equals() y .hashCode()

        System.out.println("Recorrido BFS:");
        while (!cola.isEmpty()) {
            INodo<V> actual = cola.poll();
            System.out.print(actual.getValor() + " ");

            for (INodo<V> vecino : actual.getVecinos()) {
                V valorVecino = vecino.getValor();

                // Y aquí también
                if (!visitados.contains(valorVecino)) {
                    visitados.add(valorVecino);
                    cola.add(vecino);
                }
            }
        }
        System.out.println();
    }

    // Recorrido en profundidad (DFS)
    public void dfs(K inicio) {
        if (!nodos.containsKey(inicio)) return;

        // Este Set<V> (un Set<Persona>) también
        Set<V> visitados = new HashSet<>();
        System.out.println("Recorrido DFS:");
        dfsRec(nodos.get(inicio), visitados);
        System.out.println();
    }

    private void dfsRec(INodo<V> actual, Set<V> visitados) {
        V valorActual = actual.getValor();
        visitados.add(valorActual); // Aquí
        System.out.print(valorActual + " ");

        List<INodo<V>> vecinos = actual.getVecinos();
        for (int i = vecinos.size() - 1; i >= 0; i--) {
            INodo<V> vecino = vecinos.get(i);

            // Y aquí
            if (!visitados.contains(vecino.getValor())) {
                dfsRec(vecino, visitados);
            }
        }
    }

    @Override
    public void mostrarMatrizAdyacencia() {
        System.out.println("Matriz de Adyacencia:");

        // Obtenemos las claves (tipo K) del mapa
        List<K> claves = new ArrayList<>(nodos.keySet());

        // --- Lógica de ordenamiento ---
        // Intentamos ordenar las claves, como en tu código original.
        // Esto funcionará si K es un tipo comparable (como Integer o String).
        try {
            // Este casting es un truco para intentar ordenar
            @SuppressWarnings({"unchecked", "rawtypes"})
            List<Comparable> listaOrdenable = (List<Comparable>)(List<?>) claves;
            Collections.sort(listaOrdenable);

        } catch (ClassCastException e) {
            // Si K no es comparable (ej: un objeto Persona sin 'implements Comparable'),
            // no podemos ordenarlo. Simplemente continuamos con la lista desordenada.
            System.out.println("(Advertencia: Las claves no son ordenables, se mostrarán sin orden)");
        }
        // --- Fin de la lógica de ordenamiento ---

        // Encabezado (Columnas)
        System.out.print("   ");
        for (K i : claves) {
            System.out.print(i + " "); // Imprime la clave (ej: 111)
        }
        System.out.println();

        // Filas de la matriz
        for (K i : claves) { // i es la clave de la fila (ej: 111)
            System.out.print(i + ": "); // Encabezado de la fila

            for (K j : claves) { // j es la clave de la columna (ej: 222)

                // Obtenemos los nodos usando las claves
                INodo<V> nodoI = nodos.get(i);
                INodo<V> nodoJ = nodos.get(j);

                // La lógica de adyacencia es la misma
                System.out.print(nodoI.getVecinos().contains(nodoJ) ? "1 " : "0 ");
            }
            System.out.println(); // Siguiente fila
        }
    }
    @Override
    public void mostrarListaAdyacencia() {
        System.out.println("Lista de Adyacencia:");

        // Recorremos cada entrada (Clave, Valor) del mapa de nodos
        // 'entrada' es un par: (Clave K, Valor INodo<V>)
        for (Map.Entry<K, INodo<V>> entrada : nodos.entrySet()) {

            // 1. Imprimimos la Clave (ej: 111)
            System.out.print(entrada.getKey() + ": ");

            // 2. Obtenemos la lista de vecinos de ese nodo
            List<INodo<V>> vecinos = entrada.getValue().getVecinos();

            // 3. Recorremos la lista de vecinos
            for (INodo<V> vecino : vecinos) {

                // 4. Imprimimos el VALOR (V) de cada vecino
                // (Aquí se usará el método toString() de Persona)
                System.out.print(vecino.getValor() + " ");
            }

            System.out.println(); // Siguiente línea para el próximo nodo
        }
    }


}
*/
package modelo;

import java.util.*;
import interfaces.IGrafo;
import interfaces.INodo;

public class Grafo<K, V> implements IGrafo<K, V> {

    // Clave -> Nodo (como tenías)
    private Map<K, INodo<V>> nodos = new HashMap<>();

    // pesos por clave
    // pesos[u][v] = w
    private Map<K, Map<K, Integer>> pesos = new HashMap<>();

    public void agregarNodo(K clave, V valor) {
        if (!nodos.containsKey(clave)) {
            nodos.put(clave, new Nodo<>(valor));
        }
    }

    // ======== ARISTAS SIN PESO  ========
    public void agregarArista(K origen, K destino) {
        agregarArista(origen, destino, 1, true);
    }

    // ======== ARISTAS CON PESO ========

    // No dirigido (agrega en ambos sentidos)
    public void agregarArista(K origen, K destino, int peso) {
        agregarArista(origen, destino, peso, true);
    }

    // Dirigida
    public void agregarAristaDirigida(K origen, K destino, int peso) {
        agregarArista(origen, destino, peso, false);
    }

    // Impl. común
    private void agregarArista(K origen, K destino, int peso, boolean bidireccional) {
        if (nodos.containsKey(origen) && nodos.containsKey(destino)) {
            INodo<V> nodoOrigen = nodos.get(origen);
            INodo<V> nodoDestino = nodos.get(destino);

            // Mantener tu lista de vecinos (para BFS/DFS)
            nodoOrigen.agregarVecino(nodoDestino);
            if (bidireccional) nodoDestino.agregarVecino(nodoOrigen);

            // Registrar pesos por clave
            pesos.computeIfAbsent(origen, k -> new HashMap<>()).put(destino, peso);
            if (bidireccional) {
                pesos.computeIfAbsent(destino, k -> new HashMap<>()).put(origen, peso);
            }
        }
    }

    // ===================== BFS / DFS  =====================
    public void bfs(K inicio) {
        if (!nodos.containsKey(inicio)) return;

        Set<V> visitados = new HashSet<>();
        Queue<INodo<V>> cola = new LinkedList<>();

        INodo<V> nodoInicio = nodos.get(inicio);
        cola.add(nodoInicio);
        visitados.add(nodoInicio.getValor());

        System.out.println("Recorrido BFS:");
        while (!cola.isEmpty()) {
            INodo<V> actual = cola.poll();
            System.out.print(actual.getValor() + " ");

            for (INodo<V> vecino : actual.getVecinos()) {
                V valorVecino = vecino.getValor();
                if (!visitados.contains(valorVecino)) {
                    visitados.add(valorVecino);
                    cola.add(vecino);
                }
            }
        }
        System.out.println();
    }

    public void dfs(K inicio) {
        if (!nodos.containsKey(inicio)) return;

        Set<V> visitados = new HashSet<>();
        System.out.println("Recorrido DFS:");
        dfsRec(nodos.get(inicio), visitados);
        System.out.println();
    }

    private void dfsRec(INodo<V> actual, Set<V> visitados) {
        V valorActual = actual.getValor();
        visitados.add(valorActual);
        System.out.print(valorActual + " ");

        List<INodo<V>> vecinos = actual.getVecinos();
        for (int i = vecinos.size() - 1; i >= 0; i--) {
            INodo<V> vecino = vecinos.get(i);
            if (!visitados.contains(vecino.getValor())) {
                dfsRec(vecino, visitados);
            }
        }
    }

    @Override
    public void mostrarMatrizAdyacencia() {
        System.out.println("Matriz de Adyacencia:");
        List<K> claves = new ArrayList<>(nodos.keySet());
        try {
            @SuppressWarnings({"unchecked", "rawtypes"})
            List<Comparable> listaOrdenable = (List<Comparable>)(List<?>) claves;
            Collections.sort(listaOrdenable);
        } catch (ClassCastException e) {
            System.out.println("(Advertencia: Las claves no son ordenables, se mostrarán sin orden)");
        }

        System.out.print("   ");
        for (K i : claves) System.out.print(i + " ");
        System.out.println();

        for (K i : claves) {
            System.out.print(i + ": ");
            for (K j : claves) {
                INodo<V> nodoI = nodos.get(i);
                INodo<V> nodoJ = nodos.get(j);
                System.out.print(nodoI.getVecinos().contains(nodoJ) ? "1 " : "0 ");
            }
            System.out.println();
        }
    }

    @Override
    public void mostrarListaAdyacencia() {
        System.out.println("Lista de Adyacencia:");
        for (Map.Entry<K, INodo<V>> entrada : nodos.entrySet()) {
            System.out.print(entrada.getKey() + ": ");
            for (INodo<V> vecino : entrada.getValue().getVecinos()) {
                System.out.print(vecino.getValor() + " ");
            }
            System.out.println();
        }
    }

    // ===================== DIJKSTRA =====================

    /**
     * Distancias mínimas desde 'inicio' usando Dijkstra (pesos >= 0).
     * @return un Map<K, Integer> con distancias; Integer.MAX_VALUE = inalcanzable.
     */
    public Map<K, Integer> dijkstra(K inicio) {
        if (!nodos.containsKey(inicio)) return Collections.emptyMap();

        // Distancias
        Map<K, Integer> dist = new HashMap<>();
        for (K k : nodos.keySet()) dist.put(k, Integer.MAX_VALUE);
        dist.put(inicio, 0);

        // Predecesor para reconstruir camino (opcional)
        // Si no lo necesitás, podés removerlo o exponerlo como parámetro de salida.
        Map<K, K> padre = new HashMap<>();

        // PQ por distancia
        PriorityQueue<Map.Entry<K, Integer>> pq =
                new PriorityQueue<>(Comparator.comparingInt(Map.Entry::getValue));
        pq.add(new AbstractMap.SimpleEntry<>(inicio, 0));

        Set<K> fijo = new HashSet<>(); // nodos ya extraídos con distancia fija

        while (!pq.isEmpty()) {
            Map.Entry<K, Integer> top = pq.poll();
            K u = top.getKey();
            if (fijo.contains(u)) continue;
            fijo.add(u);

            int du = dist.get(u);
            if (du == Integer.MAX_VALUE) break;

            // Vecinos por clave y peso
            Map<K, Integer> ady = pesos.getOrDefault(u, Collections.emptyMap());
            for (Map.Entry<K, Integer> e : ady.entrySet()) {
                K v = e.getKey();
                int w = e.getValue(); // peso (>= 0)
                int nd = du + w;
                if (nd < dist.get(v)) {
                    dist.put(v, nd);
                    padre.put(v, u);
                    pq.add(new AbstractMap.SimpleEntry<>(v, nd));
                }
            }
        }
        return dist;
    }

    /**
     * Reconstruye el camino mínimo desde 'origen' a 'destino' usando el mapa de padres
     * generado durante Dijkstra. Podés guardar 'padre' como campo si querés.
     */
    public List<K> reconstruirCamino(K origen, K destino, Map<K, K> padre) {
        LinkedList<K> camino = new LinkedList<>();
        if (origen == null || destino == null) return camino;

        K actual = destino;
        while (actual != null && !actual.equals(origen)) {
            camino.addFirst(actual);
            actual = padre.get(actual);
        }
        if (actual != null) camino.addFirst(origen);
        return camino;
    }
    // =============== ALGORITMO DE PRIM ==================
    public Map<K, K> prim(K origen) {
        Map<K, Integer> costo = new HashMap<>();
        Map<K, K> padre = new HashMap<>();
        Set<K> visitados = new HashSet<>();

        for (K nodo : nodos.keySet()) {
            costo.put(nodo, Integer.MAX_VALUE);
        }
        costo.put(origen, 0);

        while (visitados.size() < nodos.size()) {
            K actual = null;
            for (K nodo : nodos.keySet()) {
                if (!visitados.contains(nodo) &&
                        (actual == null || costo.get(nodo) < costo.get(actual))) {
                    actual = nodo;
                }
            }

            visitados.add(actual);

            for (Map.Entry<K, Integer> vecino : pesos.getOrDefault(actual, Collections.emptyMap()).entrySet()) {
                K destino = vecino.getKey();
                int peso = vecino.getValue();

                if (!visitados.contains(destino) && peso < costo.get(destino)) {
                    costo.put(destino, peso);
                    padre.put(destino, actual);
                }
            }
        }
        return padre; // Devuelve el árbol de expansión mínima
    }
}
