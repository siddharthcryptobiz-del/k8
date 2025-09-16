package com.study.k8.practise.dsa.todo.recursion;

import java.util.HashMap;

//You are climbing a staircase. It takes n steps to reach the top.
//
//        Each time you can either climb 1 or 2 steps. In how many distinct ways can you climb to the top?
//
//
//
//        Example 1:
//
//        Input: n = 2
//        Output: 2
//        Explanation: There are two ways to climb to the top.
//        1. 1 step + 1 step
//        2. 2 steps
public class ClimbStairs {
    public static void main(String[] args) {
        System.out.println(new ClimbStairs().climbStairs(5));
    }
    public int climbStairs(int n) {
        return climb(n, new HashMap<>());
    }

    private int climb(int n, HashMap<Integer, Integer> memo) {
        if (n <= 1) return 1;
        if (memo.containsKey(n)) return memo.get(n);
        int ways = climb(n - 1, memo) + climb(n - 2, memo);
        memo.put(n, ways);
        return ways;
    }
}
