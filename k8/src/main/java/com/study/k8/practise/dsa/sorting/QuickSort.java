package com.study.k8.practise.dsa.sorting;

public class QuickSort {

     static int noOfCalls=0;

    public static void quickSort(int[] array, int low, int high) {
        noOfCalls++;
        if (low < high) {
            int pivotIndex = partition(array, low, high);
            quickSort(array, low, pivotIndex - 1); // Sort left sub-array
            quickSort(array, pivotIndex + 1, high); // Sort right sub-array
        }
    }

    private static int partition(int[] array, int low, int high) {
        int pivot = array[high];  // Choose pivot element (last element)
        int i = low - 1;  // Index of smaller element

        for (int j = low; j < high; j++) {
            if (array[j] < pivot) {
                i++;
                // Swap elements
                int temp = array[i];
                array[i] = array[j];
                array[j] = temp;
            }
        }

        // Swap pivot element into correct position
        int temp = array[i + 1];
        array[i + 1] = array[high];
        array[high] = temp;

        return i + 1;
    }

    public static void main(String[] args) {
        int[] array = {38, 27, 43, 10, 3, 82, 9};
        quickSort(array, 0, array.length - 1);
        System.out.println("Sorted array: " + java.util.Arrays.toString(array));
        System.out.printf("No of calls: "+noOfCalls);
    }
}
