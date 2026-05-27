package run;

import javax.swing.JOptionPane;
import java.util.Deque;
import java.util.LinkedList;

public class Main4 {
    public static void main(String[] args) {
        Deque<String> listaTareas = new LinkedList<>();

        // Normales al final usando offerLast()
        listaTareas.offerLast("Revisar correos");
        listaTareas.offerLast("Actualizar reporte");

        // Urgentes al inicio usando offerFirst()
        listaTareas.offerFirst("Reiniciar servidor");
        listaTareas.offerFirst("Resolver caída del sistema");

        StringBuilder reporte = new StringBuilder("---  GESTIÓN DE TAREAS PENDIENTES ---\n\n");
        reporte.append("Orden en el que quedaron guardadas:\n");

        int i = 1;
        for (String t : listaTareas) {
            reporte.append(i).append(". ").append(t).append("\n");
            i++;
        }

        reporte.append("\n Ejecutando tareas una por una :\n");
        while (!listaTareas.isEmpty()) {
            reporte.append(" Procesado: ").append(listaTareas.pollFirst()).append("\n");
        }

    }
}