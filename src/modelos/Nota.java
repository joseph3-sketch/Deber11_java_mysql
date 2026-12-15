package modelos;

public class Nota {
    private int estudianteId;
    private int asignaturaId;
    private int id;
    private double calificacion;

    public Nota(int estudianteId, int asignaturaId, double calificacion) {
        this.estudianteId = estudianteId;
        this.asignaturaId = asignaturaId;
        this.id = id;
        this.calificacion = calificacion;
    }

    public int getEstudianteId() {
        return estudianteId;
    }

    public int getAsignaturaId() {
        return asignaturaId;
    }

    public int getId() {
        return id;
    }

    public double getCalificacion() {
        return calificacion;
    }
}
