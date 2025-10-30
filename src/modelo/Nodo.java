// Archivo: modelo/Nodo.java
package modelo;

import java.util.ArrayList;
import java.util.List;
import interfaces.INodo;

public class Nodo<T> implements INodo<T> {

    private T valor; // Valor genérico (ej: una Persona)
    private List<INodo<T>> vecinos; // Lista de vecinos genéricos

    public Nodo(T valor) {
        this.valor = valor;
        this.vecinos = new ArrayList<>();
    }

    @Override
    public T getValor() {
        return valor;
    }

    public void setValor(T valor) {
        this.valor = valor;
    }

    @Override
    public void agregarVecino(INodo<T> vecino) {
        if (!vecinos.contains(vecino)) {
            vecinos.add(vecino);
        }
    }

    @Override
    public List<INodo<T>> getVecinos() {
        return vecinos;
    }
}