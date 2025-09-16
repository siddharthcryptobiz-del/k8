package com.study.k8.practise.dsa.todo.binary_search;


import java.util.Arrays;

//Koko loves to eat bananas. There are n piles of bananas, the ith pile has piles[i] bananas. The guards have gone and will come back in h hours.
//
//        Koko can decide her bananas-per-hour eating speed of k. Each hour, she chooses some pile of bananas and eats k bananas from that pile. If the pile has less than k bananas, she eats all of them instead and will not eat any more bananas during this hour.
//
//        Koko likes to eat slowly but still wants to finish eating all the bananas before the guards return.
//
//        Return the minimum integer k such that she can eat all the bananas within h hours.
//
//
//
//        Example 1:
//
//        Input: piles = [3,6,7,11], h = 8
//        Output: 4
//        Example 2:
//
//        Input: piles = [30,11,23,4,20], h = 5
//        Output: 30
//        Example 3:
//
//        Input: piles = [30,11,23,4,20], h = 6
//        Output: 23
public class KokoEatingBanana {

    public static void main(String[] args) {

        System.out.println(minEatingSpeed(new int[]{3,6,7,11},8));
    }
    public static int minEatingSpeed(int[] piles, int h) {
        // Initialize the lower bound of the eating speed
        int minSpeed = 1;
        // Initialize the upper bound of the eating speed to the size of the largest pile
        int maxSpeed = Arrays.stream(piles).max().getAsInt();

        // Perform binary search to find the minimum eating speed
        while (minSpeed < maxSpeed) {
            // Calculate the midpoint speed
            int midSpeed = minSpeed + (maxSpeed - minSpeed) / 2;

            // Calculate the total hours needed to eat all piles at midSpeed
            int totalHours = 0;
            for (int pile : piles) {
                totalHours += (pile + midSpeed - 1) / midSpeed; // Equivalent to ceil(pile / midSpeed)
            }

            // If total hours is within the allowed hours, try a smaller speed
            if (totalHours <= h) {
                maxSpeed = midSpeed;
            } else {
                // Otherwise, try a larger speed
                minSpeed = midSpeed + 1;
            }
        }

        // Return the minimum speed at which Koko can eat all bananas within h hours
        return minSpeed;
    }
}
