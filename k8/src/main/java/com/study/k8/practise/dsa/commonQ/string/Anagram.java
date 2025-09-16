package com.study.k8.practise.dsa.commonQ.string;

public class Anagram {
    public static void main(String[] args) {
        String input1= "listen";
        String input2= "silent";
        System.out.println(isAnagram(input1, input2));
//solution 1
//        if (input1.length() != input2.length()) {
//            System.out.println("Not anagrams");
//            return;
//        }
//
//       input1= input1.chars().mapToObj(a->String.valueOf((char)a)).sorted().collect(Collectors.joining());
//        input2=input2.chars().mapToObj(a->String.valueOf((char)a)).sorted().collect(Collectors.joining());
//        if(input1.equals(input2)){
//            System.out.println("Anagrams");
//        }else {
//            System.out.println("Not anagrams");
//        }

    }

    public static boolean isAnagram(String s1, String s2) {
        if (s1.length() != s2.length()) return false;

        int[] count = new int[26]; // for lowercase English letters a-z

        for (int i = 0; i < s1.length(); i++) {
            count[s1.charAt(i) - 'a']++; // Count up for s1
            count[s2.charAt(i) - 'a']--; // Count down for s2
        }

        for (int c : count) {
            if (c != 0) return false; // If any letter isn't balanced
        }

        return true; // All letters matched
    }

}
