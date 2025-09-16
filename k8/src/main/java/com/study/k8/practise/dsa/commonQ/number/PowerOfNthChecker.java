package com.study.k8.practise.dsa.commonQ.number;

public class PowerOfNthChecker {

    public static boolean isPowerOfTwo(int n) {
        // 0 or negative numbers cannot be powers of 2
        if (n <= 0) {
            return false;
        }
        return (n & (n - 1)) == 0;
    }
    public static boolean isPowerOfTNLoop(int number, int n) {

        if (number <= 0)
            return false;

        while (number % n == 0) {
            number /= n;
        }

        return number == 1;
    }

    public static void main(String[] args) {
        int number = 8;
        int n=2;
        if (isPowerOfTNLoop(number,n)) {
            System.out.println(number + " is a power of ."+n);
        } else {
            System.out.println(number + " is NOT a power of "+n);
        }
    }
}