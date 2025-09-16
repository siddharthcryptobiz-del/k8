package com.study.k8.practise.dsa.todo.partitioning;

import java.util.Arrays;

public class DNFSorting {
    public static void sortColors(int[] arr) {
        int low = 0, curr = 0, high = arr.length - 1;

        while (curr <= high) {
            switch (arr[curr]) {
                case 0:
                    swap(arr, low++, curr++);
                    break;
                case 1:
                    curr++;
                    break;
                case 2:
                    swap(arr,  curr, high--);
                    break;
            }
        }
    }

    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void main(String[] args) {
        int[] arr = {1, 1,0, 1, 2, 1, 0};
        sortColors(arr);
        System.out.println(Arrays.toString(arr)); // Output: [0, 0, 1, 1, 2, 2]
    }
}
