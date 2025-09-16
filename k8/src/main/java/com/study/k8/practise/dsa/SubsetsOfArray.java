package com.study.k8.practise.dsa;

import java.util.*;

public class SubsetsOfArray {
    public static void main(String[] args) {

        String a ="abc";

        char[] nums = a.toCharArray();// {1, 2, 3};
        List<List<Character>> subsets = new ArrayList<>();
        generateSubsets(nums, 0, new ArrayList<>(), subsets);

        System.out.println("All subsets:");
        for (List<Character> subset : subsets) {
                System.out.println(subset);
        }
    }

    static void generateSubsets(char[] nums, int index, List<Character> current, List<List<Character>> result) {
        if (index == nums.length) {
            result.add(new ArrayList<>(current));
            return;
        }

        // Include current element
        current.add(nums[index]);
        generateSubsets(nums, index + 1, current, result);

        // Exclude current element
        current.remove(current.size() - 1);
        generateSubsets(nums, index + 1, current, result);
    }
}
