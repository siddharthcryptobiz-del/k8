package com.study.k8.practise.dsa.todo.recursion;

import java.util.ArrayList;
import java.util.List;


//Given n pairs of parentheses, write a function to generate all combinations of well-formed parentheses.
//
//
//
//        Example 1:
//
//        Input: n = 3
//        Output: ["((()))","(()())","(())()","()(())","()()()"]
//        Example 2:
//
//        Input: n = 1
//        Output: ["()"]
public class GenerateParentheses {
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        backtrack(result, new StringBuilder(), 0, 0, n);
        return result;
    }

    private void backtrack(List<String> result, StringBuilder current, int open, int close, int max) {
        if (current.length() == max * 2) {
            result.add(current.toString());
            return;
        }

        if (open < max) {
            current.append('(');
            backtrack(result, current, open + 1, close, max);
            current.deleteCharAt(current.length() - 1);
        }

        if (close < open) {
            current.append(')');
            backtrack(result, current, open, close + 1, max);
            current.deleteCharAt(current.length() - 1);
        }
    }

    // Example usage
    public static void main(String[] args) {
        GenerateParentheses gp = new GenerateParentheses();
        int n = 3;
        List<String> combinations = gp.generateParenthesis(n);
        System.out.println(combinations);
    }
}
