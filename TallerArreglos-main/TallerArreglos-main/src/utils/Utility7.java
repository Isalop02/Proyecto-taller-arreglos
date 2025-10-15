package utils;

import javax.swing.*;

public class Utility7 {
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

    public static int sumOfDigits(int number) {
        // Tomar valor absoluto para manejar números negativos
        int num = Math.abs(number);
        int sum = 0;
        
        while (num > 0) {
            sum += num % 10;
            num /= 10;
        }
        
        return sum;
    }

    public static int findMaxDigitSumIndex(int[] numbers) {
        if (numbers == null || numbers.length == 0) {
            return -1;
        }
        
        int maxSum = sumOfDigits(numbers[0]);
        int maxIndex = 0;
        
        for (int i = 1; i < numbers.length; i++) {
            int currentSum = sumOfDigits(numbers[i]);
            if (currentSum > maxSum) {
                maxSum = currentSum;
                maxIndex = i;
            }
        }
        
        return maxIndex;
    }
}
