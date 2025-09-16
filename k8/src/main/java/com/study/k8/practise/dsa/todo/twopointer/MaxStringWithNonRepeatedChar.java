package com.study.k8.practise.dsa.todo.twopointer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

//sliding window
public class MaxStringWithNonRepeatedChar {
    public static void main(String[] args) {
        String data = "abcabcbb";
        getMaxNonRepeatedChar(data).forEach(System.out::println);
    }

    private static List<String> getMaxNonRepeatedChar(String data) {
        List<String> result = new ArrayList<>();
        Map<Character, Integer> map = new HashMap<>();
        String maxString = "";
        int maxLength = 0;
        int left = 0;
        for (int right = 0; right < data.length(); right++) {
            if (map.containsKey(data.charAt(right))) {

                left = map.get(data.charAt(right)) + 1;
                map.put(data.charAt(right), right);

            } else {
                map.put(data.charAt(right), right);

                int windowLength = right - left + 1;
                 maxLength = Math.max(maxLength, windowLength);  //for max length

//                if (windowLength > maxLength) {
//                    maxLength = windowLength;
//                    result.clear();
//                    maxString = data.substring(left, right + 1);
//                    result.add(maxString);
//                }
//                if (windowLength == maxLength) {
//                    maxString = data.substring(left, right + 1);
//                    result.add(maxString);
//                }
            }
        }
        System.out.println("Max length : " + maxLength);
        return result;
    }
}
