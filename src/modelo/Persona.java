package modelo;

    public class Persona {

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

        //ver como hacerlo sin el tipo de dato Object
        @Override
        public boolean equals(Object o) {
            // 1. Comprobar si es el mismo objeto en memoria
            if (this == o) return true;

            // 2. Comprobar si 'o' es null o de una clase diferente
            if (o == null || getClass() != o.getClass()) return false;

            // 3. Convertir (cast) el objeto 'o' a Persona
            Persona persona = (Persona) o;

            // 4. Lógica de comparación manual (la parte clave)
            if (this.dni != null) {
                // Si nuestro DNI no es null, usamos el .equals() de Integer
                return this.dni.equals(persona.dni);
            } else {
                // Si nuestro DNI es null, el otro DNI también debe ser null
                return persona.dni == null;
            }
        }

        @Override
        public int hashCode() {
            // Si el DNI es null, devolvemos 0 (un hash code estándar)
            // Si no es null, devolvemos su propio hash code.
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