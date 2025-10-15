package utils;

import javax.swing.*;

public class Utility5 {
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

    public static int countMaxOccurrences(int[] numbers) {
        if (numbers == null || numbers.length == 0) {
            return 0;
        }
        
        int max = numbers[0];
        int count = 1;
        
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
                count = 1;
            } else if (numbers[i] == max) {
                count++;
            }
        }
        
        return count;
    }
}
