package com.study.k8.practise.dsa.commonQ.arrays;

//sliding window example
public class MaximumSumOfSubArrayForGivenLength {
    public static void main(String[] args) {
        int[] input=new int[]{2, 1, 5, 1, 3, 2};
        int subArrayLength=4;
        System.out.println(maxSumOfSubArray(input,subArrayLength));
    }

    private static int maxSumOfSubArray(int[] input, int subArrayLength) {
        int max=Integer.MIN_VALUE;

        int current=0;
        for(int i=0;i<subArrayLength;i++){
            current+=input[i];
            max=current;
        }
        for(int i=subArrayLength;i<input.length;i++){
            current=current+input[i]-input[i-subArrayLength];
            if(max<current){
                max=current;
            }
        }

        return max;
    }
}
