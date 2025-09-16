package com.study.k8.practise.dsa.commonQ.number;

import java.util.stream.IntStream;

public class Factorial {
    public static void main(String[] args) {
        int input = 0;
        System.out.println(IntStream.rangeClosed(1,input).reduce(1,(a,b)->a*b));

//      int result=  factorial(input);
//        System.out.println(result);
    }

    private static int factorial(int input) {
        if(input==1){
            return 1;
        }
        return input*factorial(input-1);
    }

}
