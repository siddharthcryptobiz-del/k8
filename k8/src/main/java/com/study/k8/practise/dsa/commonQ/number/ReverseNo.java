package com.study.k8.practise.dsa.commonQ.number;

public class ReverseNo {
    public static void main(String[] args) {
        int input = 12345;
        System.out.println(reverseNumber(input));
    }

    private static int reverseNumber(int input) {
        int reverse=0;
        while(input>0){
           int digit= input%10;
           reverse=reverse*10+digit;
           input=input/10;
        }
        return reverse;
    }
}
