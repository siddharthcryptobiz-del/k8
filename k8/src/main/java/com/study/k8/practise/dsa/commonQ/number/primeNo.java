package com.study.k8.practise.dsa.commonQ.number;

import java.util.stream.IntStream;

public class primeNo {

    public static void main(String[] args) {
        int input = 17;
        System.out.println(isPrime(input));
    }

    public static boolean isPrime(int n) {
        if (n <= 1) return false;
        if (n == 2 || n == 3) return true;
        if (n % 2 == 0 || n % 3 == 0) return false;

        for (int i = 5; i * i <= n; i += 6) {
            if (n % i == 0 || n % (i + 2) == 0) return false;
        }

        return true;
    }


    public static boolean isPrime2(int number) {
        // Check if the number is less than 2, which is not a prime number
        if (number < 2) {
            return false;
        }

        // Create a stream of numbers from 2 to the square root of the number
        return IntStream.rangeClosed(2, (int) Math.sqrt(number))  // Range from 2 to sqrt(number)
                .noneMatch(i -> number % i == 0);  // Check if there's any divisor
    }
}
