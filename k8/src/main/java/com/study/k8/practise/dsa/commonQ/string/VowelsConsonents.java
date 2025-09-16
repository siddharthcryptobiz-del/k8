package com.study.k8.practise.dsa.commonQ.string;

public class VowelsConsonents {
    public static void main(String[] args) {
//        List<Character> vowels = List.of('a', 'e', 'i', 'o', 'u');
        String input = "helloworld";
//        Map<Boolean,List<Character>> result = input.chars().mapToObj(c -> (char) c).collect(Collectors.partitioningBy(a -> vowels.contains(a)));
//        System.out.println("Vowels: " + result.get(true).size());
//        System.out.println("Consonents: " + result.get(false).size());

        String cleaned = input.toLowerCase().replaceAll("[^a-z]", ""); // remove non-letters

        long vowels = cleaned.chars()
                .filter(c -> "aeiou".indexOf(c) != -1)
                .count();

        long consonants = cleaned.length() - vowels;

        System.out.println("Vowels: " + vowels);
        System.out.println("Consonants: " + consonants);

    }
}
