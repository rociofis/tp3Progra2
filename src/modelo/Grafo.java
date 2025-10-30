// Archivo: modelo/Grafo.java
package modelo;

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