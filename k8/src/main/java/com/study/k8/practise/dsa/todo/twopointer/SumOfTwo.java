package com.study.k8.practise.dsa.todo.twopointer;

import java.util.*;
//two pointer example : array must  be sorted
public class SumOfTwo {
    public static void main(String[] args) {
        int[] data = {0, 3, 3, 2, 4, 5, 6, 8};
        int target = 6;
        System.out.println(sumOfTwo(data, target));
    }

    private static List<List<Integer>> sumOfTwo(int[] data, int target) {
        List<List<Integer>> pairs = new ArrayList<>();
        Arrays.sort(data);
        Arrays.stream(data).forEach(System.out::print);

        int n = data.length - 1;
        int i = 0;
        while (i < n) {
            if (data[i] + data[n] == target) {
                pairs.add(List.of(i, n));
                n--;
                i++;
            } else if (data[i] + data[n] > target) {
                n--;
            } else {
                i++;
            }
        }
        return pairs;
    }
}
