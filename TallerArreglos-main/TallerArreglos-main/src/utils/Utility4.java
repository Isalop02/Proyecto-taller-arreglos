package utils;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class Utility4 {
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

    public static List<Integer> findNumbersEndingWithFour(int[] numbers) {
        List<Integer> positions = new ArrayList<>();
        for (int i = 0; i < numbers.length; i++) {
            // Usar valor absoluto para manejar números negativos
            if (Math.abs(numbers[i]) % 10 == 4) {
                // Sumar 1 para mostrar posiciones desde 1 en lugar de 0
                positions.add(i + 1);
            }
        }
        return positions;
    }
}
