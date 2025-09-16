package com.study.k8.practise.dsa.commonQ.number;

public class Swap {
    public static void main(String[] args) {
        int a=12;
        int b=34;
         a=a^b;
         b=a^b;
         a=a^b;
        System.out.println("a: "+a);
        System.out.println("b: "+b);
    }
}
