package com.study.k8.practise.dsa.todo.binary_search;

//You are given an integer array bloomDay, an integer m and an integer k.
//
//        You want to make m bouquets. To make a bouquet, you need to use k adjacent flowers from the garden.
//
//        The garden consists of n flowers, the ith flower will bloom in the bloomDay[i] and then can be used in exactly one bouquet.
//
//        Return the minimum number of days you need to wait to be able to make m bouquets from the garden. If it is impossible to make m bouquets return -1.
//
//
//
//        Example 1:
//
//        Input: bloomDay = [1,10,3,10,2], m = 3, k = 1
//        Output: 3
//        Explanation: Let us see what happened in the first three days. x means flower bloomed and _ means flower did not bloom in the garden.
//        We need 3 bouquets each should contain 1 flower.
//        After day 1: [x, _, _, _, _]   // we can only make one bouquet.
//        After day 2: [x, _, _, _, x]   // we can only make two bouquets.
//        After day 3: [x, _, x, _, x]   // we can make 3 bouquets. The answer is 3.
public class MinDaysToMakeMBouquets {
    public int minDays(int[] bloomDay, int m, int k) {
        // If it's impossible to make m bouquets, return -1
        if (m * k > bloomDay.length) {
            return -1;
        }

        // Initialize the minimum and maximum days from the bloomDay array
        int minDays = Integer.MAX_VALUE, maxDays = Integer.MIN_VALUE;
        for (int day : bloomDay) {
            minDays = Math.min(minDays, day);
            maxDays = Math.max(maxDays, day);
        }

        // Use binary search to find the minimum day
        int left = minDays, right = maxDays;
        while (left < right) {
            int mid = (left + right) >>> 1;
            if (canMakeBouquets(bloomDay, m, k, mid)) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }

    // Helper method to check if it's possible to make the required number of bouquets by day 'currentDay'
    private boolean canMakeBouquets(int[] bloomDay, int m, int k, int currentDay) {
        int bouquets = 0, cnt = 0;
        for (int day : bloomDay) {
            if (day <= currentDay) {
                cnt++;
                if (cnt == k) {
                    bouquets++;
                    cnt = 0;
                }
            } else {
                cnt = 0;
            }
        }
        return bouquets >= m;
    }
}
