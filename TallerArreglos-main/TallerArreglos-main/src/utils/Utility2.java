package utils;

import javax.swing.*;

public class Utility2 {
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

    public static boolean isPrime(int number) {
        if (number <= 1) {
            return false;
        }
        if (number == 2) {
            return true;
        }
        if (number % 2 == 0) {
            return false;
        }
        for (int i = 3; i * i <= number; i += 2) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static int findLargestPrimeIndex(int[] numbers) {
        int maxPrimeIndex = -1;
        int maxPrime = Integer.MIN_VALUE;
        
        for (int i = 0; i < numbers.length; i++) {
            if (isPrime(numbers[i]) && numbers[i] > maxPrime) {
                maxPrime = numbers[i];
                maxPrimeIndex = i;
            }
        }
        
        return maxPrimeIndex;
    }
}
