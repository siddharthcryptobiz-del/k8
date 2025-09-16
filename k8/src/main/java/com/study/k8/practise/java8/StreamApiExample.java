package com.study.k8.practise.java8;

import java.util.*;
import java.util.stream.*;

public class StreamApiExample {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David", "Eve");

        // 1. filter: Filter elements based on a condition
        List<String> filteredNames = names.stream()
                                          .filter(name -> name.startsWith("A"))
                                          .collect(Collectors.toList());
        System.out.println("Filtered Names: " + filteredNames);

        // 2. map: Transform elements
        List<Integer> nameLengths = names.stream()
                                         .map(String::length)
                                         .collect(Collectors.toList());
        System.out.println("Name Lengths: " + nameLengths);

        // 3. sorted: Sort elements
        List<String> sortedNames = names.stream()
                                        .sorted()
                                        .collect(Collectors.toList());
        System.out.println("Sorted Names: " + sortedNames);


//        // Sorting using Comparator with stream().sorted()
        List<String> sortedNamesStream = names.stream()
                .sorted((a,b)->b.compareTo(a)) // Ascending order
                .collect(Collectors.toList());
        System.out.println("Sorted Names Desc (Using Comparator): " + sortedNamesStream);


        // 4. distinct: Remove duplicates
        List<Integer> numbers = Arrays.asList(1, 2, 2, 3, 4, 4, 5);
        List<Integer> distinctNumbers = numbers.stream()
                                               .distinct()
                                               .collect(Collectors.toList());
        System.out.println("Distinct Numbers: " + distinctNumbers);

        // 5. limit: Limit the number of elements
        List<String> limitedNames = names.stream()
                                         .limit(3)
                                         .collect(Collectors.toList());
        System.out.println("Limited Names: " + limitedNames);

        // 6. skip: Skip the first n elements
        List<String> skippedNames = names.stream()
                                         .skip(2)
                                         .collect(Collectors.toList());
        System.out.println("Skipped Names: " + skippedNames);

        // 7. forEach: Perform an action for each element
        System.out.print("Names: ");
        names.stream().forEach(name -> System.out.print(name + " "));
        System.out.println();

        // 8. reduce: Combine elements into a single result
        Optional<String> concatenatedNames = names.stream()
                                                  .reduce((name1, name2) -> name1 + ", " + name2);
        concatenatedNames.ifPresent(result -> System.out.println("Concatenated Names: " + result));

        // 9. collect: Collect elements into a collection
        Set<String> nameSet = names.stream()
                                   .collect(Collectors.toSet());
        System.out.println("Names as Set: " + nameSet);

        // 10. anyMatch: Check if any element matches a condition
        boolean hasNameStartingWithD = names.stream()
                                            .anyMatch(name -> name.startsWith("D"));
        System.out.println("Any name starting with D: " + hasNameStartingWithD);

        // 11. allMatch: Check if all elements match a condition
        boolean allNamesHaveLengthGreaterThan2 = names.stream()
                                                      .allMatch(name -> name.length() > 2);
        System.out.println("All names have length > 2: " + allNamesHaveLengthGreaterThan2);

        // 12. noneMatch: Check if no elements match a condition
        boolean noNameStartsWithZ = names.stream()
                                         .noneMatch(name -> name.startsWith("Z"));
        System.out.println("No name starts with Z: " + noNameStartsWithZ);

        // 13. findFirst: Get the first element
        Optional<String> firstName = names.stream().findFirst();
        firstName.ifPresent(name -> System.out.println("First Name: " + name));

        // 14. findAny: Get any element
        Optional<String> anyName = names.stream().findAny();
        anyName.ifPresent(name -> System.out.println("Any Name: " + name));

        // 15. flatMap: Flatten nested structures
        List<List<String>> nestedList = Arrays.asList(
            Arrays.asList("A", "B"),
            Arrays.asList("C", "D")
        );
        List<String> flatList = nestedList.stream()
                                          .flatMap(Collection::stream)
                                          .collect(Collectors.toList());
        System.out.println("Flat List: " + flatList);

        // 16. peek: Perform an action on each element (useful for debugging)
        List<String> peekedNames = names.stream()
                                        .peek(name -> System.out.println("Processing: " + name))
                                        .collect(Collectors.toList());
        System.out.println("Peeked Names: " + peekedNames);

        // 17. count: Count the number of elements
        long count = names.stream().count();
        System.out.println("Count of Names: " + count);

        // 18. toArray: Convert stream to array
        String[] nameArray = names.stream().toArray(String[]::new);
        System.out.println("Names as Array: " + Arrays.toString(nameArray));
    }
}