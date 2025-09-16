package com.study.k8.practise.dsa.commonQ.string;

public class RemoveSpace {
    public static void main(String[] args) {
        String data="hello world";
        System.out.println(removeWhiteSpaceEfficient(data));
//        System.out.println(Arrays.stream(data.split("")).filter(a->!a.equals(" ")).collect(Collectors.joining()));
    }

    public static String removeWhiteSpaceEfficient(String input) {
        StringBuilder sb = new StringBuilder();
        for (char c : input.toCharArray()) {
            if (!Character.isWhitespace(c)) {
                sb.append(c);
            }
        }
        return sb.toString();
    }

}
