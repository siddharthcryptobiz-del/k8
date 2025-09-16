package com.study.k8.practise.dsa.commonQ.arrays;

import java.util.ArrayList;
import java.util.List;

//sliding window
//To solve the Minimum Size Subarray Sum problem in Java,
// where you're given an array of positive integers nums
// and a positive integer target, the goal is
// to find the minimal length of a contiguous subarray of which
// the sum is greater than or equal to target. If no such subarray exists, return 0.

public class SmallestSubarraySum {

    public static void main(String[] args) {
        int[] input={2, 3, 1, 2, 4, 3};
        System.out.println(smallestSubarraySum(input,7));
    }


    private static List<Integer> smallestSubarraySum(int[] data, int target){
        List<Integer> result=new ArrayList<>();
        int left=0;
        int sum=0;
        int minLength=Integer.MAX_VALUE;
        for(int right=0;right<data.length;right++){
            sum+=data[right];
            while(sum>=target){
              int windowLength=right-left+1;
              minLength=Math.min(minLength,windowLength);
              sum-=data[left++];
            }
        }
        System.out.println(minLength);
        return result;
    }
}
