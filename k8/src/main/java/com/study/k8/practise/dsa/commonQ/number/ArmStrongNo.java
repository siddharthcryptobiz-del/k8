package com.study.k8.practise.dsa.commonQ.number;

public class ArmStrongNo {
    public static void main(String[] args) {
        int input = 153;
        System.out.println(isArmstrong(input));
    }

    private static boolean isArmstrong(int input) {
        int originalNumber = input;
        int sum = 0;
        int numberOfDigits = String.valueOf(input).length();
        while (input != 0) {
            int digit = input % 10;
            sum += Math.pow(digit, numberOfDigits);
            input /= 10;
        }

        if (sum == originalNumber) {
           return true;
        }
        return false;
    }
}
