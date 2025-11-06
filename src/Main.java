/*import modelo.Grafo;
import modelo.Persona;

public class Main {
    public static void main(String[] args) {

        // 1. Crear las Personas (los 'Valores' V)
        Persona p1 = new Persona(111, "Ana");
        Persona p2 = new Persona(222, "Beto");
        Persona p3 = new Persona(333, "Carla");
        Persona p4 = new Persona(444, "David");

        // 2. Crear el Grafo
        // Le decimos que K = Integer (para el DNI)
        // Y que V = Persona (para el objeto)
        Grafo<Integer, Persona> grafoDePersonas = new Grafo<>();

        // 3. Agregar Nodos
        // La 'Clave' K es el DNI
        // El 'Valor' V es el objeto Persona
        grafoDePersonas.agregarNodo((Integer) p1.getDni(), p1);
        grafoDePersonas.agregarNodo((Integer) p2.getDni(), p2);
        grafoDePersonas.agregarNodo((Integer) p3.getDni(), p3);
        grafoDePersonas.agregarNodo((Integer) p4.getDni(), p4);

        // Agregar un nodo duplicado (no debería hacer nada)
        grafoDePersonas.agregarNodo(111, p1);

        // 4. Agregar Aristas (conexiones usando las Claves K)
        grafoDePersonas.agregarArista(111, 222); // Ana <-> Beto
        grafoDePersonas.agregarArista(111, 333); // Ana <-> Carla
        grafoDePersonas.agregarArista(222, 333); // Beto <-> Carla
        // David (444) no está conectado a nadie

        // 5. Mostrar el Grafo
        System.out.println("--- Lista de Adyacencia ---");
        grafoDePersonas.mostrarListaAdyacencia();

        System.out.println("\n--- Matriz de Adyacencia ---");
        grafoDePersonas.mostrarMatrizAdyacencia();

        // 6. Probar Recorridos (iniciando desde la Clave K = 111)
        System.out.println("\n--- Recorridos desde Ana (111) ---");

        System.out.println("BFS:");
        grafoDePersonas.bfs(111);

        System.out.println("\nDFS:");
        grafoDePersonas.dfs(111);
    }
}
*/

import modelo.Grafo;
import modelo.Persona;
import java.util.Map;

public class Main {
    public static void main(String[] args) {

        // 1. Crear las Personas (los 'Valores' V)
        Persona p1 = new Persona(111, "Ana");
        Persona p2 = new Persona(222, "Beto");
        Persona p3 = new Persona(333, "Carla");
        Persona p4 = new Persona(444, "David");

        // 2. Crear el Grafo
        Grafo<Integer, Persona> grafoDePersonas = new Grafo<>();

        // 3. Agregar Nodos (Clave = DNI, Valor = Persona)
        grafoDePersonas.agregarNodo(p1.getDni(), p1);
        grafoDePersonas.agregarNodo(p2.getDni(), p2);
        grafoDePersonas.agregarNodo(p3.getDni(), p3);
        grafoDePersonas.agregarNodo(p4.getDni(), p4);

        // Agregar un nodo duplicado (no debería hacer nada)
        grafoDePersonas.agregarNodo(111, p1);

        // 4. Agregar Aristas (no dirigidas). Si tu Grafo setea peso=1 por defecto, Dijkstra funciona.
        grafoDePersonas.agregarArista(111, 222); // Ana <-> Beto (peso 1)
        grafoDePersonas.agregarArista(111, 333); // Ana <-> Carla (peso 1)
        grafoDePersonas.agregarArista(222, 333); // Beto <-> Carla (peso 1)
        // David (444) no está conectado a nadie → distancia INF desde 111

        // 5. Mostrar el Grafo
        System.out.println("--- Lista de Adyacencia ---");
        grafoDePersonas.mostrarListaAdyacencia();

        System.out.println("\n--- Matriz de Adyacencia ---");
        grafoDePersonas.mostrarMatrizAdyacencia();

        System.out.println("\n--- Recorridos desde Ana (111) ---");
        System.out.println("BFS:");
        grafoDePersonas.bfs(111);
        System.out.println("\nDFS:");
        grafoDePersonas.dfs(111);

        System.out.println("\n--- Dijkstra desde 111 ---");
        Map<Integer, Integer> dist = grafoDePersonas.dijkstra(111);

        for (Map.Entry<Integer, Integer> e : dist.entrySet()) {
            Integer destino = e.getKey();
            Integer d = e.getValue();
            String etiqueta = switch (destino) {
                case 111 -> "Ana";
                case 222 -> "Beto";
                case 333 -> "Carla";
                case 444 -> "David";
                default -> destino.toString();
            };
            if (d == Integer.MAX_VALUE) {
                System.out.println("111 -> " + destino + " (" + etiqueta + ") = INF");
            } else {
                System.out.println("111 -> " + destino + " (" + etiqueta + ") = " + d);
            }
        }

        // 6. Ejecutar Prim desde Ana (111)
        System.out.println("\n--- Árbol de Expansión Mínima (MST) con Prim desde 111 ---");
        Map<Integer, Integer> mst = grafoDePersonas.prim(111);

        // Mostrar el árbol de expansión mínima
        for (Map.Entry<Integer, Integer> entry : mst.entrySet()) {
            Integer destino = entry.getKey();
            Integer padre = entry.getValue();
            String etiquetaDestino = switch (destino) {
                case 111 -> "Ana";
                case 222 -> "Beto";
                case 333 -> "Carla";
                case 444 -> "David";
                default -> destino.toString();
            };
            String etiquetaPadre = switch (padre) {
                case 111 -> "Ana";
                case 222 -> "Beto";
                case 333 -> "Carla";
                case 444 -> "David";
                default -> padre.toString();
            };
            System.out.println(destino + " " + etiquetaDestino + " -> " + padre + " " + etiquetaPadre);
        }
    }
}
/*
¿Cómo hacer para que el grafo sea dirigido?

Para que el grafo sea dirigido, solo hay que dejar "nodoOrigen.agregarVecino(nodoDestino); para que solamente vaya del origen al destino
Actualmente agrega la conexión en ambos sentidos (es no dirigido). Para hacerlo dirigido, simplemente eliminaría la línea que agrega la conexión de vuelta


¿Se puede recorrer igual?

Sí, se puede recorrer exactamente igual. Los algoritmos BFS y DFS funcionan perfectamente en grafos dirigidos,a excepción de el algoritmo de PRIM.
No requieren ningún cambio, ya que simplemente siguen las aristas (vecinos) disponibles desde cada nodo.
En un grafo dirigido, solo seguirán las 'flechas' (las conexiones de un solo sentido).
 */