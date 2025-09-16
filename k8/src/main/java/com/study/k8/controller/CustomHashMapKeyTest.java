package com.study.k8.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Objects;

@RestController
public class CustomHashMapKeyTest {

    @Autowired
    TestService service;

    @GetMapping("/k8/welcome")
    public ResponseEntity<String> test() {
        return ResponseEntity.ok("Welcome to the special training ");
    }

    @GetMapping("/test")
    public void test2(){
        System.out.println(service);
        System.out.println(service.counter);
    }

    @GetMapping("/update")
    public void update(){
        System.out.println(service);
        System.out.println(service.incrementCounter());
    }


    public static void main(String[] args) {


        HashMap<Person,String> data=new HashMap<>();
        data.put(new Person(10,"aman"),"1");
        data.put(new Person(10,"aman2"),"2");

        System.out.println(data.get(new Person(10,"aman2")));

        System.out.println(data);
    }
}


class ThreadDemo implements Runnable {
    @Override
    public void run() {
        for (int i = 0; i < 3; i++)
            System.out.println("Printing " + i + " from " + Thread.currentThread());
    }
}

final class Person {
    private final int age;
    private final String name;

    public Person(int age, String name) {
        this.age = age;
        this.name = name;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        return age == ((Person) obj).age && name.equals(((Person) obj).name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(age, name);
    }
}

