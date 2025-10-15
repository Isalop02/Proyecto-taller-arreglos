package arrays_exercises;

import utils.Utility10;
import javax.swing.*;

public class Exercise10 {
    public static void execute() {
        try {
            // Solicitar la cantidad de personas a registrar
            String input = JOptionPane.showInputDialog("Ingrese la cantidad de estudiantes a registrar:");
            if (input == null) return;
            
            int cantidad = Integer.parseInt(input);
            if (cantidad <= 0) {
                JOptionPane.showMessageDialog(null, "La cantidad debe ser un número positivo.");
                return;
            }
            
            // Leer los datos de las personas
            Utility10.Persona[] personas = Utility10.leerDatosPersonas(cantidad);
            
            // Generar y mostrar el informe
            String informe = Utility10.generarInforme(personas);
            
            // Mostrar el resultado en un JTextArea con scroll
            JTextArea textArea = new JTextArea(informe);
            textArea.setEditable(false);
            JScrollPane scrollPane = new JScrollPane(textArea);
            scrollPane.setPreferredSize(new java.awt.Dimension(500, 300));
            
            JOptionPane.showMessageDialog(null, scrollPane, "Estadísticas de la Universidad", 
                JOptionPane.INFORMATION_MESSAGE);
                
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Por favor ingrese un número válido.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Ocurrió un error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
