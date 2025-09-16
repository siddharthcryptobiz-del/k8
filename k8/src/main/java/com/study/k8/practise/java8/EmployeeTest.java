package com.study.k8.practise.java8;

import java.util.*;
import java.util.function.IntSupplier;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class EmployeeTest {
    public static void main(String[] args) {

        Employee employee1 = new Employee(25, 50000, "John");
        Employee employee2 = new Employee(26, 20000, "Adesh");
        Employee employee3 = new Employee(32, 14000, "Sandesh");
        Employee employee4 = new Employee(19, 8000, "Naveen");
        List<Employee> employees = List.of(employee1, employee2, employee3, employee4);

        List<Employee> sortedData=  employees.stream().sorted(Comparator.comparing(Employee::getName).reversed()).
                                    filter((a)->a.getSalary()>10000 && a.getAge()>25).
                                    collect(Collectors.toList());

        System.out.println("Sorted Employees: "+sortedData);


        List<String> data=List.of("India","Australia","United States of America","Jashan");
        String newData= String.valueOf(data.stream().map(String :: toUpperCase).max(Comparator.comparingInt(String::length)));
        System.out.println(newData);

        List<Product> products=List.of(new Product("pen",10,"stationary"),
                new Product("pencil",5,"stationary"),
                new Product("apple",100,"food"),
                new Product("mango",200,"food"),
                new Product("banana",40,"food"),
                new Product("bike",10000,"vehicle"));

        Map<String,Optional<String>> result2=products.stream().collect(Collectors.groupingBy(Product::getCategory,Collectors.mapping(Product::getName,Collectors.maxBy(Comparator.reverseOrder()))));
        System.out.println(result2);

//        Map result=data.stream().collect(Collectors.groupingBy(Product::getCategory,Collectors.summingInt(Product::getPrice)));
//        System.out.println(result);

//        Map result=data.stream().filter(a->a.getPrice()>100).collect(Collectors.groupingBy(Product::getCategory,Collectors.toList()));
//        System.out.println(result);

//        Map result=data.stream().collect(Collectors.groupingBy(Product::getCategory,Collectors.mapping(Product::getPrice,Collectors.maxBy(Comparator.naturalOrder()))));
//        System.out.println(result);

//        Map<String, List<Integer>> result = data.stream()
//                .collect(Collectors.groupingBy(Product::getCategory,
//                        Collectors.mapping(Product::getPrice, Collectors.toList())));
//        System.out.println(result);


        List<String> data1=Arrays.asList("a,b,c", "d,e", "f");
        List result1=data1.stream().flatMap(a->Arrays.stream(a.split(","))).collect(Collectors.toList());
        System.out.println(result1);

//        List<String> result= data.stream().map(Product::getCategory).distinct().collect(Collectors.toList());
//        System.out.println(result);


//        List<Integer> result= data.stream().sorted(Comparator.comparingInt(Product::getPrice).reversed()).limit(3).map(Product::getPrice).collect(Collectors.toList());
//        System.out.println(result);

//        Stream.iterate(new int[]{0, 1}, arr -> new int[]{arr[1], arr[0] + arr[1]})
//                .mapToInt(arr1 -> arr1[0]).limit(10).forEach(System.out::println);


        
//       Map data1= data.stream().sorted(Comparator.comparing(Product::getName)).collect(Collectors.groupingBy(Product::getCategory));
//    //    Product data1=data.stream().max(Comparator.comparing(Product::getPrice)).get();
//        System.out.println(data1);

        List<Integer> data2=List.of(1,2,3,4,5,6,7,8,9,10);
//        Map data1=data.stream().collect(Collectors.partitioningBy(a->a%2==0, Collectors.summingInt(Integer::intValue)));
//        System.out.println(data1);


//        // Grouping numbers into multiple categories
        Map<String, List<Integer>> result = data2.stream()
                .collect(Collectors.groupingBy(num -> {
                    if (num % 2 == 0 && num % 3 == 0) {
                        return "Divisible by 2 and 3";
                    } else if (num % 2 == 0) {
                        return "Divisible by 2";
                    } else if (num % 3 == 0) {
                        return "Divisible by 3";
                    } else {
                        return "Others";
                    }
                }));

        System.out.println(result);

        List<String> countries=List.of("India","Australia","Australia","USA","India","India");
        String resultcountries =countries.stream().collect(Collectors.groupingBy(s -> s, Collectors.counting()))
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue()) // Find the entry with the maximum count
                .map(Map.Entry::getKey).get(); // Get the string
        System.out.println(resultcountries);

        String a="vnskjlnfsjdskvm";

        System.out.println(a.chars().mapToObj(c->String.valueOf((char)c)).collect(Collectors.groupingBy(String::valueOf,Collectors.counting()))
                .entrySet().stream().max(Map.Entry.comparingByValue()).map(Map.Entry::getKey).get()
        );

        System.out.println(countries.stream().collect(Collectors.groupingBy(String::valueOf,Collectors.counting())).
                entrySet().stream().max(Map.Entry.comparingByValue()).get()
        );


//        String data="vkhbehkgsaaaaaiygfvdsvhjsb";
//        Map.Entry<String, Long> result= data.chars()
//                .mapToObj(c-> String.valueOf((char) c))
//                .collect(Collectors.groupingBy(s -> s, Collectors.counting()))
//                        .entrySet().stream().max(Map.Entry.comparingByValue()).get();
//        System.out.println(result);
    }
}
