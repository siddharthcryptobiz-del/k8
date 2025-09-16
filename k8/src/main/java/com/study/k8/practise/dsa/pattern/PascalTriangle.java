package com.study.k8.practise.dsa.pattern;

public class PascalTriangle {
    public static void main(String[] args) {
        int n = 5; // Number of rows

        for (int i = 0; i < n; i++) {
            // Print leading spaces for alignment
            for (int j = 0; j < n - i; j++) {
                System.out.print(" ");
            }

            int number = 1;
            for (int k = 0; k <= i; k++) {
                System.out.print(number + " ");
                // Calculate next number in the row
                number = number * (i - k) / (1+k);
            }

            System.out.println(); // Move to next line
        }
    }
}
