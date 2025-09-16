package com.study.k8.practise.dsa.commonQ.number;


import java.util.stream.Stream;

public class Fibonacci {
    public static void main(String[] args) {
        int n = 10;
        int a = 0;
        int b = 1;
        System.out.print(a + " " + b + " ");
        for (int i = 2; i < n; i++) {
            int next = a + b;
            System.out.print(next + " ");
            a = b;
            b = next;

        }


//        Stream.iterate(new int[]{0,1},a->new int[]{a[1],a[0]+a[1]}).limit(10)
//                .map(a->Integer.valueOf(a[0]))
//                .forEach(System.out::print);
    }
}
