package com.study.k8.practise.dsa.colllection.impl;

import java.util.Comparator;
import java.util.PriorityQueue;

public class PriorityQueueTest {
    public static void main(String[] args) {
        PriorityQueue<Student> data=new PriorityQueue(new MyComparator());
        data.add(new Student(10,"Jashan"));
        data.add(new Student(1,"Hrmn"));
        data.add(new Student(15,"Nvnt"));
        System.out.println(data);
    }
}

class MyComparator implements Comparator<Student>{

    @Override
    public int compare(Student o1, Student o2) {
        return Integer.valueOf(o1.getRollNo()).compareTo(Integer.valueOf(o2.getRollNo()));
    }
}
class Student{
    private int rollNo;
    private String name;

    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Student(int rollNo, String name) {
        this.rollNo = rollNo;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Student{" +
                "rollNo=" + rollNo +
                ", name='" + name + '\'' +
                '}';
    }
}
