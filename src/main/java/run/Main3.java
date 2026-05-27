package run;

import modelos.Paciente;

import javax.swing.JOptionPane;
import java.util.PriorityQueue;

public class Main3 {
    public static void main(String[] args) {
        PriorityQueue<Paciente> salaEspera = new PriorityQueue<>();

        // Registrar 6 pacientes en desorden de gravedad
        salaEspera.offer(new Paciente("Andrés", 3));
        salaEspera.offer(new Paciente("Beatriz", 1));
        salaEspera.offer(new Paciente("Carlos", 2));
        salaEspera.offer(new Paciente("Diana", 1));
        salaEspera.offer(new Paciente("Eduardo", 3));
        salaEspera.offer(new Paciente("Fabiola", 2));

        StringBuilder reporte = new StringBuilder("--- 🩺 PRIORIDADES HOSPITALARIAS ---\n\n");
        reporte.append("El sistema los ordenará automáticamente por gravedad (1 es primero):\n\n");

        int turno = 1;
        while (!salaEspera.isEmpty()) {
            reporte.append(turno).append("º en atender: ").append(salaEspera.poll()).append("\n");
            turno++;
        }

        JOptionPane.showMessageDialog(null, reporte.toString(), "Ejercicio 3", JOptionPane.INFORMATION_MESSAGE);
    }
}