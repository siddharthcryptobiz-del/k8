package com.study.k8.practise.dsa.todo.twopointer;

public class ReverseString {

    public static void main(String[] args) {
        String data="redder";
        //solution 1
//        System.out.println(Arrays.stream(data.split("")).reduce("", (a, b) -> b + a));

        //solution 2
        char letters[] =data.toCharArray();
        int end=letters.length-1;
        for(int i=0;i<letters.length;i++){
            if(i>end){
                break;
            }
            char temp=letters[i];
            letters[i]=letters[end];
            letters[end]=temp;
            end--;
        }
        String result=String.valueOf(letters);
        System.out.println(result);
    }
}
