package arrays_exercises;

import utils.Utility3;
import javax.swing.*;

public class Exercise3 {
    public static void execute(){
        // Obtener los 10 primeros números primos entre 100 y 300
        int[] primos = Utility3.getTenPrimesBetween100And300();
        
        // Mostrar los números primos encontrados
        StringBuilder mensaje = new StringBuilder("Los 10 números primos entre 100 y 300 son:\n\n");
        
        for (int i = 0; i < primos.length; i++) {
            mensaje.append("Número ").append(i + 1).append(": ").append(primos[i]).append("\n");
        }
        
        JOptionPane.showMessageDialog(null, mensaje.toString());
    }
}
