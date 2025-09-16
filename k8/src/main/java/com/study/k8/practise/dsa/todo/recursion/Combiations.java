package com.study.k8.practise.dsa.todo.recursion;

import java.util.ArrayList;
import java.util.List;

//Given two integers n and k, return all possible combinations of k numbers chosen from the range [1, n].
//
//        You may return the answer in any order.
//
//
//
//        Example 1:
//
//        Input: n = 4, k = 2
//        Output: [[1,2],[1,3],[1,4],[2,3],[2,4],[3,4]]
//        Explanation: There are 4 choose 2 = 6 total combinations.
//        Note that combinations are unordered, i.e., [1,2] and [2,1] are considered to be the same combination.


public class Combiations {

    public static void main(String[] args) {
        List<List<Integer>> res= combine(4,2);
        System.out.println(res);
    }

    public static List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(result, new ArrayList<>(), 1, n, k);
        return result;
    }

    private static void backtrack(List<List<Integer>> result, List<Integer> tempList, int start, int n, int k) {
        if (tempList.size() == k) {
            result.add(new ArrayList<>(tempList));
            return;
        }
        for (int i = start; i <= n; i++) {
            tempList.add(i);
            backtrack(result, tempList, i + 1, n, k);
            tempList.remove(tempList.size() - 1);
        }
    }


}
