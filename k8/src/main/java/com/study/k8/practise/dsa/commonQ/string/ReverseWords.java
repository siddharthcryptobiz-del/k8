package com.study.k8.practise.dsa.commonQ.string;

import java.util.Arrays;
import java.util.stream.Collectors;

public class ReverseWords {
    public static void main(String[] args) {


        String data="i am a boy";
        String res =Arrays.stream(data.split(" ")).map(a->new StringBuilder(a).reverse()).collect(Collectors.joining(" "));
        System.out.println(res);
    }

}
