package com.study.k8.design_pattern.singleton;

import java.io.*;
import java.lang.reflect.InvocationTargetException;

public class SingletonBreaker {

    public static void main(String[] args) throws NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException, IOException, ClassNotFoundException, CloneNotSupportedException {

//
        TestSingleton testSingleton=TestSingleton.getInstance();
        System.out.println(testSingleton);

//        Runnable r=() -> {
//            TestSingleton testSingleton=TestSingleton.getInstance();
//            System.out.println(testSingleton+ " printed by "+ Thread.currentThread());
//        };
//
//        for(int i=0;i<10;i++){
//            Thread t=new Thread(r);
//            t.start();
//        }


//        Constructor<?> constructor=TestSingleton.class.getDeclaredConstructor();
//        constructor.setAccessible(true);
//        TestSingleton testSingleton1= (TestSingleton) constructor.newInstance();
//        System.out.println(testSingleton1);



//        ObjectOutputStream outputStream=new ObjectOutputStream(new FileOutputStream("serialize.sr"));
//        outputStream.writeObject(testSingleton);
//        outputStream.close();
//
//        ObjectInputStream inputStream=new ObjectInputStream(new FileInputStream("serialize.sr"));
//        TestSingleton testSingleton1=(TestSingleton)inputStream.readObject();
//        inputStream.close();
//
//        System.out.println(testSingleton1);


        // Attempt to clone the singleton object
//        TestSingleton testSingleton1 = (TestSingleton) testSingleton.clone();
//        System.out.println("Cloned Instance: " + testSingleton);


    }
}
