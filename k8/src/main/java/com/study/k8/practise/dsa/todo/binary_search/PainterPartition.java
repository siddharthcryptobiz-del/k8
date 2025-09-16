package com.study.k8.practise.dsa.todo.binary_search;

//Given an array arr[] of n boards, where each board has a certain length, and k painters,
// each taking 1 unit time to paint 1 unit length, the task is to determine the minimum time required to paint all the boards.
// Each painter can only paint contiguous boards.

public class PainterPartition {

    // Function to check if it's possible to paint all boards within 'maxTime' using 'k' painters
    public static boolean isPossible(int[] arr, int k, int maxTime) {
        int painters = 1;
        int currentSum = 0;

        for (int length : arr) {
            if (currentSum + length > maxTime) {
                painters++;
                currentSum = length;
                if (painters > k) {
                    return false;
                }
            } else {
                currentSum += length;
            }
        }
        return true;
    }

    // Function to find the minimum time to paint all boards using 'k' painters
    public static int minTime(int[] arr, int k) {
        int n = arr.length;
        int low = 0, high = 0;

        // Calculate the sum of all board lengths and find the maximum board length
        for (int length : arr) {
            high += length;
            low = Math.max(low, length);
        }

        // Perform binary search to find the minimum time
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (isPossible(arr, k, mid)) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return low;
    }

    public static void main(String[] args) {
        int[] arr = {5, 10, 30, 20, 15};
        int k = 3;
        System.out.println("Minimum time to paint all boards: " + minTime(arr, k));
    }
}
