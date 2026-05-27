package run;

import javax.swing.JOptionPane;
import java.util.LinkedList;
import java.util.Queue;

    public class Main1 {
        public static void main(String[] args) {
            Queue<String> colaBanco = new LinkedList<>();

            // Agregar 8 clientes
            colaBanco.offer("Carlos");
            colaBanco.offer("María");
            colaBanco.offer("Juan");
            colaBanco.offer("Ana");
            colaBanco.offer("Luis");
            colaBanco.offer("Elena");
            colaBanco.offer("Pedro");
            colaBanco.offer("Sofía");

            StringBuilder reporte = new StringBuilder("---  SUCURSAL BANCARIA ---\n\n");
            reporte.append("Cola inicial: ").append(colaBanco).append("\n\n");

            while (!colaBanco.isEmpty()) {
                reporte.append("En espera: ").append(colaBanco.peek()).append("\n");
                String atendido = colaBanco.poll();
                reporte.append(" Atendido: ").append(atendido).append("\n");
                reporte.append("Restantes: ").append(colaBanco.size()).append("\n\n");
            }

            reporte.append("Todos atendidos");
            JOptionPane.showMessageDialog(null, reporte.toString(), "Ejercicio 1", JOptionPane.INFORMATION_MESSAGE);
        }
    }

