package modelos;

public class Paciente implements Comparable<Paciente> {
    private String nombre;
    private int prioridad; // 1 = Emergencia, 2 = Urgente, 3 = Consulta general

    public Paciente(String nombre, int prioridad) {
        this.nombre = nombre;
        this.prioridad = prioridad;
    }

    @Override
    public int compareTo(Paciente otro) {
        return Integer.compare(this.prioridad, otro.prioridad);
    }

    @Override
    public String toString() {
        String tipoPrioridad = switch (prioridad) {
            case 1 -> "Emergencia";
            case 2 -> "Urgente";
            default -> "Consulta general";
        };
        return nombre + " (" + tipoPrioridad + ")";
    }
}
