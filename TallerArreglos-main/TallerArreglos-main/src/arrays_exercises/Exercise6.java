package arrays_exercises;

import utils.Utility6;
import javax.swing.*;

public class Exercise6 {
    public static void execute(){
        // Pedir 10 números al usuario
        int[] numeros = Utility6.readTenIntegers();
        
        // Calcular el promedio entero
        int promedio = Utility6.calculateAverage(numeros);
        
        // Verificar si el promedio está en el arreglo
        boolean promedioEnArreglo = Utility6.isInArray(numeros, promedio);
        
        // Construir mensaje de resultado
        StringBuilder mensaje = new StringBuilder("Números ingresados: ");
        for (int num : numeros) {
            mensaje.append(num).append(" ");
        }
        
        mensaje.append("\n\nEl promedio entero es: ").append(promedio).append("\n");
        
        if (promedioEnArreglo) {
            mensaje.append("El promedio SÍ se encuentra en el arreglo.");
        } else {
            mensaje.append("El promedio NO se encuentra en el arreglo.");
        }
        
        JOptionPane.showMessageDialog(null, mensaje.toString());
    }
}
