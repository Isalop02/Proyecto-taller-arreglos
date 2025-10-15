package utils;

import javax.swing.*;

public class Utility1 {
    public static int[] readTenIntegers() {
        int[] numbers = new int[10];
        for (int i = 0; i < 10; i++) {
            boolean validInput = false;
            while (!validInput) {
                try {
                    String input = JOptionPane.showInputDialog("Ingrese el número " + (i + 1) + ":");
                    if (input == null) {
                        System.exit(0); // Si el usuario cierra el diálogo, termina el programa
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

    public static int findLargestNumberIndex(int[] numbers) {
        int maxIndex = 0;
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > numbers[maxIndex]) {
                maxIndex = i;
            }
        }
        return maxIndex;
    }
}
