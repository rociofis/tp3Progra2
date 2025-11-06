package modelo;

import interfaces.IPersona;

public class Persona implements IPersona {

        private Integer dni;
        private String nombre;

        public Persona(Integer dni, String nombre) {
            this.dni = dni;
            this.nombre = nombre;
        }

        public Integer getDni() {
            return dni;
        }

        public String getNombre() {
            return nombre;
        }

        @Override
        public String toString() {
            return nombre + " (DNI:" + dni + ")";
        }

        @Override
        public boolean equals(Object o) {

            if (this == o) return true;

            if (o == null || getClass() != o.getClass()) return false;

            Persona persona = (Persona) o;

            if (this.dni != null) {

                return this.dni.equals(persona.dni);
            } else {

                return persona.dni == null;
            }
        }

        @Override
        public int hashCode() {

            return (this.dni != null) ? this.dni.hashCode() : 0;
        }
    }

/*
package modelo;

public class Persona<T> {
    private final T dni;
    private final String nombre;

    public Persona(T dni, String nombre) {
        this.dni = dni;
        this.nombre = nombre;
    }

    public T getDni() {
        T dni1 = dni;
        return dni1;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return nombre + " (DNI: " + dni + ")";
    }

    public boolean equalsPersona(Persona<T> p) {
        if (p == null) return false;
        if (this == p) return true;

        // null-safe comparison
        if (dni != null) {
            return dni.equals(p.dni);
        } else {
            return p.dni == null;
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Persona<?> other)) return false;

        if (dni != null) {
            return dni.equals(other.dni);
        } else {
            return other.dni == null;
        }
    }


    @Override
    public int hashCode() {
        return (dni != null) ? dni.hashCode() : 0;
    }
}
*/