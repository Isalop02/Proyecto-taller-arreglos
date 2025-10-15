package arrays_exercises;

import utils.Utility9;
import javax.swing.*;
import java.util.List;

public class Exercise9 {
    public static void execute(){
        // Pedir 10 números al usuario
        int[] numeros = Utility9.readTenIntegers();
        
        // Generar las secuencias de números
        List<String> secuencias = Utility9.generateNumberSequences(numeros);
        
        // Construir el mensaje de resultado
        StringBuilder mensaje = new StringBuilder("Números ingresados: ");
        for (int num : numeros) {
            mensaje.append(num).append(" ");
        }
        
        mensaje.append("\n\nSecuencias generadas:\n\n");
        
        for (String secuencia : secuencias) {
            mensaje.append(secuencia).append("\n\n");
        }
        
        // Mostrar el resultado en un JOptionPane con scroll para mejor visualización
        JTextArea textArea = new JTextArea(mensaje.toString());
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new java.awt.Dimension(400, 300));
        
        JOptionPane.showMessageDialog(null, scrollPane, "Secuencias de Números", JOptionPane.INFORMATION_MESSAGE);
    }
}
