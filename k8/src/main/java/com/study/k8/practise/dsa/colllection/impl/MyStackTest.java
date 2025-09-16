package com.study.k8.practise.dsa.colllection.impl;

import java.util.Arrays;


public class MyStackTest{
    public static void main(String[] args) {
        MyStack stack=new MyStack();
        System.out.println(stack.empty());
        // push
        stack.push("A");
        stack.push("B");
        stack.push("C");
        stack.push("D");
        stack.push("E");
        stack.push("F");

        System.out.println(stack);

        //pop
        System.out.println(stack.pop());
        System.out.println(stack);

        //peek
        System.out.println(stack.peek());
        System.out.println(stack);
        //empty
        System.out.println(stack.empty());
        //search

//        baseArr[0]=1;
//        expandArray();
    }

}

class MyStack {
    int currentSize=5;
     Object[] baseArr=new Object[currentSize];
     int loadFactor=2;
     int top=0;


    public  void push(Object a){
       if(this.top==this.currentSize){
           expandArray();
       }
       baseArr[top]=a;
       top++;
    }

    public  Object pop(){
        Object data=baseArr[top-1];
        baseArr[top-1]=null;
        top--;
        return data;
    }

    public  Object peek(){
        return baseArr[top-1];
    }

    private void expandArray(){
        System.out.println("Before expanding : "+baseArr.length);
        baseArr = Arrays.copyOf(baseArr,baseArr.length*loadFactor);
        System.out.println("After expanding : " +baseArr.length);
        currentSize=baseArr.length;

    }

    @Override
    public String toString() {
        return "MyStack{" +
                "baseArr=" + Arrays.toString(baseArr) +
                '}';
    }

    public boolean empty() {
       return top==0?true:false;
    }
}


