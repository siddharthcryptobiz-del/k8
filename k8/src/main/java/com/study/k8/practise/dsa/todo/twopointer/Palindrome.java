package com.study.k8.practise.dsa.todo.twopointer;

import java.util.stream.IntStream;

public class Palindrome {
    public static void main(String[] args) {
        String data="A man, a plan, a canal: Panama";
        //solution
            String cleaned = data.replaceAll("[^A-Za-z0-9]", "").toLowerCase();
        System.out.println(
                IntStream.range(0, data.length() / 2)
                    .allMatch(i -> data.charAt(i) == data.charAt(cleaned.length() - 1 - i))

                           );
        System.out.println(isPalindrome(data));
    }
    public static boolean isPalindrome(String s) {
        int left = 0, right = s.length() - 1;

        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }

        return true;
    }

}
