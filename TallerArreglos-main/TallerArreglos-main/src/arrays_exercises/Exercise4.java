package arrays_exercises;

import utils.Utility4;
import javax.swing.*;
import java.util.List;

public class Exercise4 {
    public static void execute(){
        // Pedir 10 números al usuario
        int[] numeros = Utility4.readTenIntegers();
        
        // Encontrar posiciones de números terminados en 4
        List<Integer> posiciones = Utility4.findNumbersEndingWithFour(numeros);
        
        // Construir mensaje de resultado
        StringBuilder mensaje = new StringBuilder("Números ingresados: ");
        for (int num : numeros) {
            mensaje.append(num).append(" ");
        }
        
        mensaje.append("\n\nNúmeros terminados en 4 encontrados en las posiciones: ");
        
        if (posiciones.isEmpty()) {
            mensaje.append("No se encontraron números terminados en 4.");
        } else {
            for (int i = 0; i < posiciones.size(); i++) {
                if (i > 0) {
                    mensaje.append(", ");
                }
                mensaje.append(posiciones.get(i));
            }
        }
        
        JOptionPane.showMessageDialog(null, mensaje.toString());
    }
}
