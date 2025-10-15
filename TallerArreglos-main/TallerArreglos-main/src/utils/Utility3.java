package utils;

import javax.swing.*;

public class Utility3 {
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

    public static int[] findPrimesInRange(int start, int end, int count) {
        int[] primes = new int[count];
        int found = 0;
        
        for (int num = start; num <= end && found < count; num++) {
            if (isPrime(num)) {
                primes[found] = num;
                found++;
            }
        }
        
        if (found < count) {
            JOptionPane.showMessageDialog(null, 
                "Solo se encontraron " + found + " números primos entre " + start + " y " + end);
        }
        
        return primes;
    }

    public static int[] getTenPrimesBetween100And300() {
        return findPrimesInRange(100, 300, 10);
    }
}
