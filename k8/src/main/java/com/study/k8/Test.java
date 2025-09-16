package com.study.k8;

import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

public class Test {
    public static void main(String[] args) {
        List<Double> data = new Random().doubles(100000000).boxed().collect(Collectors.toList());


        long start = System.nanoTime();
// sequential:
        double sumSeq = data.stream()
                .mapToDouble(x -> heavyCompute(x))
                .sum();
        long timeSeq = System.nanoTime() - start;

        start = System.nanoTime();
// parallel:
        double sumPar = data.parallelStream()
                .mapToDouble(x -> heavyCompute(x))
                .sum();
        long timePar = System.nanoTime() - start;

        System.out.printf("Seq: %d ms; Par: %d ms%n",
                timeSeq/1_000_000, timePar/1_000_000);
    }

    private static double heavyCompute(Double x) {
        return x*2;
    }
}
