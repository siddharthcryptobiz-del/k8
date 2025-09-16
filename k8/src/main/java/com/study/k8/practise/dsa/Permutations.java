package com.study.k8.practise.dsa;

import java.util.*;

public class Permutations {
    public static void main(String[] args) {
        String a = "ABC";
        int[] ab = new int[]{1, 2, 3};
        permuteApnaClg(a, "");
        List<List<Character>> result=new ArrayList<>();
        permute(a.toCharArray(),0,result);
        System.out.println(result);
    }
    private static void permuteApnaClg(String str, String perm) {
        if (str.length() == 0) {
            System.out.println(perm);
            return;
        }
        for (int i = 0; i < str.length(); i++) {
            String curr = String.valueOf(str.charAt(i));
            String remain = str.substring(0, i) + str.substring(i + 1);
            permuteApnaClg(remain, perm + curr);
        }
    }

    static void permute(char[] nums, int index, List<List<Character>> result) {
        if (index == nums.length) {
            List<Character> current = new ArrayList<>();
            for (char num : nums) {
                current.add(num);
            }
            result.add(current);
            return;
        }

        for (int i = index; i < nums.length; i++) {
            swap(nums, i, index); // Choose
            permute(nums, index + 1, result); // Explore
            swap(nums, i, index); // Un-choose (backtrack)
        }
    }

    static void swap(char[] nums, int i, int j) {
        char temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}
