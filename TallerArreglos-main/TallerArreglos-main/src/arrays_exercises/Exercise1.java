package arrays_exercises;

import utils.Utility1;
import javax.swing.*;

public class Exercise1 {
    public static void execute(){
        // Pedir 10 números al usuario
        int[] numeros = Utility1.readTenIntegers();
        
        // Encontrar la posición del número mayor
        int posicionMayor = Utility1.findLargestNumberIndex(numeros);
        
        // Mostrar el resultado
        JOptionPane.showMessageDialog(null, 
            "Números ingresados: " + java.util.Arrays.toString(numeros) + 
            "\nEl número mayor es: " + numeros[posicionMayor] + 
            "\nSe encuentra en la posición: " + (posicionMayor + 1));
    }
}
