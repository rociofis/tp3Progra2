package interfaces;

import java.util.List;

public interface INodo<T> {

    T getValor(); // Devuelve el valor (ej: una Persona)

    void agregarVecino(INodo<T> vecino);
    List<INodo<T>> getVecinos();
}
