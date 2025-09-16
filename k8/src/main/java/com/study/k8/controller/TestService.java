package com.study.k8.controller;

import org.springframework.stereotype.Service;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;

@Service
public class TestService {

    public int counter = 0;

    public ThreadLocal<Integer> threadLocalCounter = ThreadLocal.withInitial(() -> 0);


    public void test() {
        System.out.println("Hello");
    }

    public int incrementCounter() {
        int counter = threadLocalCounter.get();
        counter++;
        threadLocalCounter.set(counter);
        return counter;
    }


    public static void main(String[] args) {
        Deque q=new ArrayDeque();
        q.add(1);
        q.addFirst(2);
        q.addLast(4);
        System.out.println(q);
    }

}
