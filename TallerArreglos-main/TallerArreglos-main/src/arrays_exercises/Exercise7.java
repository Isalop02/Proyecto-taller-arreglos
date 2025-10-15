package arrays_exercises;

import utils.Utility7;
import javax.swing.*;

public class Exercise7 {
    public static void execute(){
        // Pedir 10 números al usuario
        int[] numeros = Utility7.readTenIntegers();
        
        // Encontrar la posición del número con mayor suma de dígitos
        int posicion = Utility7.findMaxDigitSumIndex(numeros);
        int numero = numeros[posicion];
        int sumaDigitos = Utility7.sumOfDigits(numero);
        
        // Construir mensaje de resultado
        StringBuilder mensaje = new StringBuilder("Números ingresados: ");
        for (int num : numeros) {
            mensaje.append(num).append(" ");
        }
        
        mensaje.append("\n\nEl número con la mayor suma de dígitos es: ").append(numero);
        mensaje.append("\nSu suma de dígitos es: ").append(sumaDigitos);
        mensaje.append("\nSe encuentra en la posición: ").append(posicion + 1);
        
        JOptionPane.showMessageDialog(null, mensaje.toString());
    }
}
