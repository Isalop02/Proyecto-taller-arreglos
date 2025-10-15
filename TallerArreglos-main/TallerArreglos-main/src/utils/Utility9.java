package utils;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class Utility9 {
    public static int[] readTenIntegers() {
        int[] numbers = new int[10];
        for (int i = 0; i < 10; i++) {
            boolean validInput = false;
            while (!validInput) {
                try {
                    String input = JOptionPane.showInputDialog("Ingrese el número " + (i + 1) + ":");
                    if (input == null) {
                        System.exit(0);
                    }
                    numbers[i] = Integer.parseInt(input);
                    validInput = true;
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null, "Por favor ingrese un número entero válido.");
                }
            }
        }
        return numbers;
    }

    public static List<String> generateNumberSequences(int[] numbers) {
        List<String> sequences = new ArrayList<>();
        
        for (int i = 0; i < numbers.length; i++) {
            StringBuilder sequence = new StringBuilder("Números del 1 al " + numbers[i] + ": ");
            
            if (numbers[i] >= 1) {
                for (int j = 1; j <= numbers[i]; j++) {
                    sequence.append(j);
                    if (j < numbers[i]) {
                        sequence.append(", ");
                    }
                }
            } else {
                sequence.append("No hay números enteros positivos hasta ").append(numbers[i]);
            }
            
            sequences.add(sequence.toString());
        }
        
        return sequences;
    }
}
