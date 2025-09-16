package com.study.k8.practise.dsa.todo.binary_search;

import java.util.Arrays;

public class BookAllocation {
//minimum of the maximum

//    Given an array arr[] where arr[i] denotes the number of pages in the i-th book, and an integer k
//    representing the number of students, allocate books to students such that the maximum number of pages assigned to a student is minimized.
//
//    Constraints:
//    Each book must be allocated to exactly one student.
//    Each student must be allocated at least one book.
//    Books must be allocated in a contiguous sequence.


    public static void main(String[] args) {
        int[] arr = {12, 67, 90, 34};
        int k = 2;
        int result = -1;
        int rangeMin=Arrays.stream(arr).min().getAsInt();
        int rangeMax=Arrays.stream(arr).sum();
        while (rangeMin<=rangeMax){
            int mid=rangeMin+(rangeMax-rangeMin)/2;
            if(isValid(arr,k,mid)){
                result=mid;
                rangeMax=mid-1;
            }else{
                rangeMin=mid+1;
            }
        }
        System.out.println("Minimum maximum pages: " + result);
    }

    private static boolean isValid(int[] arr, int k,int maxPages) {
        int studentCount = 1;
        int currentSum = 0;
        for(int pages:arr){
           if(currentSum+pages>maxPages){
               studentCount++;
               currentSum=pages;
               if (studentCount > k) return false;
           }else{
               currentSum+= pages;
           }
        }
        return true;
    }
}
