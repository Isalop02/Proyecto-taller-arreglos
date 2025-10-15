package arrays_exercises;

import utils.Utility5;
import javax.swing.*;

public class Exercise5 {
    public static void execute(){
        // Pedir 10 números al usuario
        int[] numeros = Utility5.readTenIntegers();
        
        // Contar cuántas veces se repite el número mayor
        int repeticiones = Utility5.countMaxOccurrences(numeros);
        
        // Encontrar el número mayor para mostrarlo en el mensaje
        int maximo = numeros[0];
        for (int num : numeros) {
            if (num > maximo) {
                maximo = num;
            }
        }
        
        // Mostrar resultados
        String mensaje = "Números ingresados: ";
        for (int num : numeros) {
            mensaje += num + " ";
        }
        
        mensaje += "\n\nEl número mayor es: " + maximo;
        mensaje += "\nSe repite " + repeticiones + " vez/veces en el arreglo.";
        
        JOptionPane.showMessageDialog(null, mensaje);
    }
}
