package com.study.k8.practise.dsa.todo.twopointer;

import java.util.*;

//
//
//Topics
//        Companies
//        You are given a string s and an array of strings words. All the strings of words are of the same length.
//
//        A concatenated string is a string that exactly contains all the strings of any permutation of words concatenated.
//
//        For example, if words = ["ab","cd","ef"], then "abcdef", "abefcd", "cdabef", "cdefab", "efabcd", and "efcdab" are all concatenated strings. "acdbef" is not a concatenated string because it is not the concatenation of any permutation of words.
//        Return an array of the starting indices of all the concatenated substrings in s. You can return the answer in any order.
//
//
//
//        Example 1:
//
//        Input: s = "barfoothefoobarman", words = ["foo","bar"]
//
//        Output: [0,9]
//
//        Explanation:
//
//        The substring starting at 0 is "barfoo". It is the concatenation of ["bar","foo"] which is a permutation of words.
//        The substring starting at 9 is "foobar". It is the concatenation of ["foo","bar"] which is a permutation of words.

public class SubstringWithConcatinationOfAllWords {
    public static void main(String[] args) {
        System.out.println(findSubstring("barfoothefoobarman", new String[]{"foo", "bar", "the"}));

    }

    public static List<Integer> findSubstring(String s, String[] words) {
        List<Integer> result = new ArrayList<>();
        if (s == null || words == null || words.length == 0) return result;

        int wordLen = words[0].length();
        int wordCount = words.length;
        int totalLen = wordLen * wordCount;

        if (s.length() < totalLen) return result;

        // Create a frequency map for the words
        Map<String, Integer> wordMap = new HashMap<>();
        for (String word : words) {
            wordMap.put(word, wordMap.getOrDefault(word, 0) + 1);
        }

        // Iterate through the string
        for (int i = 0; i <= s.length() - totalLen; i++) {
            Map<String, Integer> seen = new HashMap<>();
            int j = 0;
            while (j < wordCount) {

                int wordStart = i + j * wordLen;

                String word = s.substring(wordStart, wordStart + wordLen);

                if (!wordMap.containsKey(word)) {
                    break;
                }

                seen.put(word, seen.getOrDefault(word, 0) + 1);

                if (seen.get(word) > wordMap.get(word)) {
                    break;
                }
                j++;
            }
            if (j == wordCount) {
                result.add(i);
            }
        }

        return result;
    }
}
