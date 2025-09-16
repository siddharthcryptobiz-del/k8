package com.study.k8.practise.java8;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class FunctionalInterfacesExample {
    public static void main(String[] args) {

        Function<Person,Integer> f=a->a.age;
        System.out.println(f.apply(new Person(20,"jashan")));

        Predicate<Person> p=a->a.age==21?true:false;
        System.out.println(p.test(new Person(20,"harman")));

        Consumer<Person> c=a->System.out.println(a.age);
        c.accept(new Person(10,"navneet"));

        Supplier<Integer> s=()->new Person(15,"wendy").age;
        System.out.println(s.get());

        MyFunction mf=(a,b)->a*b;
        System.out.println(mf.myMethod(1,2));

        System.out.println(MyFunction.test());

    }
}

/*
Summary of Functional Interfaces:
Function<T, R>: Takes an argument of type T and returns a result of type R. Used for transformations.

Predicate<T>: Takes an argument of type T and returns a boolean. Used for testing conditions.

Consumer<T>: Takes an argument of type T and performs an action, but returns no result. Used for side effects (e.g., printing, modifying data).

Supplier<R>: Provides a result of type R without taking any input. Used for generating or providing values.
 */
class Person{
    int age;
    String name;

    public Person(int age, String name) {
        this.age = age;
        this.name = name;
    }
}

@FunctionalInterface
interface MyFunction{

    public Integer myMethod(Integer a,Integer b);

    public static String test(){
        return "Static method called";
    }

}
