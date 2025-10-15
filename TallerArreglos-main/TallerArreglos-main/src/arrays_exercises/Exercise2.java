package arrays_exercises;

import utils.Utility2;
import javax.swing.*;

public class Exercise2 {
    public static void execute(){
        // Pedir 10 números al usuario
        int[] numeros = Utility2.readTenIntegers();
        
        // Encontrar la posición del número primo más grande
        int posicionMayorPrimo = Utility2.findLargestPrimeIndex(numeros);
        
        // Mostrar resultados
        if (posicionMayorPrimo == -1) {
            JOptionPane.showMessageDialog(null, 
                "Números ingresados: " + java.util.Arrays.toString(numeros) + 
                "\nNo se encontraron números primos en la lista.");
        } else {
            JOptionPane.showMessageDialog(null, 
                "Números ingresados: " + java.util.Arrays.toString(numeros) + 
                "\nEl número primo más grande es: " + numeros[posicionMayorPrimo] + 
                "\nSe encuentra en la posición: " + (posicionMayorPrimo + 1));
        }
    }
}
