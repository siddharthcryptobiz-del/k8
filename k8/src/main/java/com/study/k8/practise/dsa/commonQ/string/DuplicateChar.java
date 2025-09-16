package com.study.k8.practise.dsa.commonQ.string;

import java.util.stream.Collectors;

public class DuplicateChar {
    public static void main(String[] args) {
        String input = "helloworld";

        System.out.println(
                input.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(c -> c, Collectors.counting()))
                        .entrySet().stream().filter(e -> e.getValue() > 1).map(e -> e.getKey()).collect(Collectors.toList())
        );

    }
}
