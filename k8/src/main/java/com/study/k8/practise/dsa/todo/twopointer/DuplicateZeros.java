package com.study.k8.practise.dsa.todo.twopointer;

import java.util.Arrays;

public class DuplicateZeros {
    public static void main(String[] args) {
        int data[]={1, 0, 4, 2, 0, 7, 0};
        duplicateZeroes(data);
      for(int i:data){
          System.out.print(i+" ");
      }
    }

    private static void duplicateZeroes(int[] data) {
        int totalZeroes=0;
        for(int a : data){
            if(a==0) totalZeroes++;
        }

        int i=data.length-1,
            j=data.length+totalZeroes-1;

        while (i!=j){
          moveElements(data,i,j);
          j--;
          if(data[i]==0){
              moveElements(data,i,j);
              j--;
          }
          i--;
        }
    }

    private static void moveElements(int[] data, int i, int j) {
        if(j<data.length){
            data[j]=data[i];
        }
    }
}
