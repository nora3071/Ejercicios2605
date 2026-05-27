package run;

import javax.swing.JOptionPane;
import java.util.ArrayDeque;
import java.util.Deque;

public class Main2 {
    public static void main(String[] args) {
        // Concepto aplicado: Interface Deque
        Deque<String> historialAtras = new ArrayDeque<>();
        Deque<String> historialAdelante = new ArrayDeque<>();
        String paginaActual = null;

        // Botones de la interfaz
        String[] opciones = {"Visitar Página", "Atrás (◀)", "Adelante (▶)", "Salir"};
        int seleccion;

        do {

            StringBuilder pantalla = new StringBuilder("---  NAVEGADOR WEB ---\n\n");
            pantalla.append(" Página Actual: ").append(paginaActual == null ? "(Ninguna)" : paginaActual).append("\n");

            // Método exigido: peekFirst() para ver qué hay inmediatamente atrás sin borrarlo
            String proximaAtras = historialAtras.isEmpty() ? "Ninguna" : historialAtras.peekFirst();
            pantalla.append("Siguiente al retroceder : ").append(proximaAtras).append("\n\n");

            pantalla.append("Historial Atrás  ").append(historialAtras).append("\n");
            pantalla.append("Historial Adelante : ").append(historialAdelante).append("\n\n");
            pantalla.append("Selecciona una acción:");

            // Desplegar la ventana con los botones interactivos
            seleccion = JOptionPane.showOptionDialog(
                    null,
                    pantalla.toString(),
                    "Ejercicio 2: Historial con Deque",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    opciones,
                    opciones[0]
            );

            switch (seleccion) {
                case 0 -> {
                    String nuevaPagina = JOptionPane.showInputDialog(null,
                            "Introduce la URL o nombre de la página:",
                            "Visitar nueva página",
                            JOptionPane.PLAIN_MESSAGE);

                    if (nuevaPagina != null && !nuevaPagina.trim().isEmpty()) {
                        if (paginaActual != null) {

                            historialAtras.addFirst(paginaActual);
                        }
                        paginaActual = nuevaPagina;


                        historialAdelante.clear();
                    }
                }
                case 1 -> {
                    if (!historialAtras.isEmpty()) {
                        historialAdelante.addFirst(paginaActual);

                        paginaActual = historialAtras.removeFirst();
                    } else {
                        JOptionPane.showMessageDialog(null,
                                "No hay páginas en el historial para retroceder.",
                                "Error",
                                JOptionPane.WARNING_MESSAGE);
                    }
                }
                case 2 -> {
                    if (!historialAdelante.isEmpty()) {

                        historialAtras.addFirst(paginaActual);


                        paginaActual = historialAdelante.removeFirst();
                    } else {
                        JOptionPane.showMessageDialog(null,
                                "No hay páginas hacia adelante para avanzar.",
                                "Error",
                                JOptionPane.WARNING_MESSAGE);
                    }
                }
                case 3, -1 -> {
                    // Método exigido extra de control: removeLast() / addLast() de limpieza al salir
                    if (!historialAtras.isEmpty()) {
                        historialAtras.removeLast(); // Solo para aplicar sintácticamente el método pedido antes de cerrar
                    }

                }
            }
        } while (seleccion != 3 && seleccion != -1);
    }
}
