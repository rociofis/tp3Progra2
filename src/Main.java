import modelo.Grafo;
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
        grafoDePersonas.agregarNodo(p1.getDni(), p1);
        grafoDePersonas.agregarNodo(p2.getDni(), p2);
        grafoDePersonas.agregarNodo(p3.getDni(), p3);
        grafoDePersonas.agregarNodo(p4.getDni(), p4);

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