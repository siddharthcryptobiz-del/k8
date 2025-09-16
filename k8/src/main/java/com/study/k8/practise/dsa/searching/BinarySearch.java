package com.study.k8.practise.dsa.searching;

public class BinarySearch {
    // Binary search algorithm
    public static int binarySearch(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;
        
        while (left <= right) {
            int mid = left + (right - left) / 2;  // Calculate middle index
            
            // Check if the target is at the middle
            if (arr[mid] == target) {
                return mid;  // Return the index if target is found
            }
            // If the target is smaller, search in the left half
            else if (arr[mid] > target) {
                right = mid - 1;
            }
            // If the target is larger, search in the right half
            else {
                left = mid + 1;
            }
        }
        
        return -1;  // Return -1 if target is not found
    }

    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 7, 9, 11};
        int target = 5;
        
        int result = binarySearch(arr, target);
        if (result == -1) {
            System.out.println("Element not found");
        } else {
            System.out.println("Element found at index: " + result);
        }
    }
}
