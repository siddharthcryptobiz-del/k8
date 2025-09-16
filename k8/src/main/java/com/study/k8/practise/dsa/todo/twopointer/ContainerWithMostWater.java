package com.study.k8.practise.dsa.todo.twopointer;

public class ContainerWithMostWater {

    public static void main(String[] args) {
        int[] height = {1, 8, 6, 2, 5, 4, 8, 3, 7};
        calculateMostWater(height);
    }

    private static void calculateMostWater(int[] height) {
        int end = height.length - 1;
        int start = 0;
        int maxWater = 0;
        int result[] = new int[2];
        while (end > start) {
            int water = Math.min(height[start], height[end]) * (end - start);
            if (water > maxWater) {
                maxWater = water;
                result[0] = start;
                result[1] = end;
            }
            if (height[start] > height[end]) {
                end--;
            } else {
                start++;
            }
        }

        System.out.println("Maximum water : " + maxWater);
        System.out.println("Indices of lines forming max area: [" + result[0] + ", " + result[1] + "]");
    }
}

