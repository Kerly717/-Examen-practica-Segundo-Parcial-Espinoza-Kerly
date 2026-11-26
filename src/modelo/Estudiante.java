package modelo;

public record Estudiante(int matricula, String nombre, String carrera) {

    public Estudiante {
        if (matricula <= 0 || nombre == null || nombre.isBlank() || carrera == null || carrera.isBlank())
            throw new IllegalArgumentException("Estudiante invalido");
    }

    public String toString() {
        return matricula + " - " + nombre + " (" + carrera + ")";
    }
}
