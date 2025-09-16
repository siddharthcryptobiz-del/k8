package com.study.k8.practise.java8;

import java.util.Comparator;

public class CustomComparator implements Comparator<Employee> {


    @Override
    public int compare(Employee o1, Employee o2) {
//        if(o1.getAge()==o2.getAge())
//            return 0;
//        return o1.getAge()>o2.getAge()?1:-1;

       return o2.getName().compareTo(o1.getName());
    }
}
