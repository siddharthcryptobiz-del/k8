package com.study.k8.practise.thread;

//class ThreadDemo extends Thread {
//    @Override
//    public void run() {
//        int count=0;
//        for (int i=0;i<10;i++){
//            System.out.println("Printed "+count +" by "+this.getName());
//            count++;
//        }
//
//    }
//}

//class ThreadDemo implements Runnable {
//    @Override
//    public void run() {
//        int count=0;
//        for (int i=0;i<10;i++){
//            System.out.println("Printed "+count +" by "+Thread.currentThread().getName());
//            count++;
//        }
//
//    }
//}

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.*;
import java.util.stream.Collectors;

public class MainDemo {

    private static int getFactorial(int num){
        if(num==1){
            return 1;
        }
       return num*getFactorial(num-1);
    }
    public static void main(String[] args) throws InterruptedException, ExecutionException {


        Callable<Integer> c=()->{
        return getFactorial(5);
        };

        ExecutorService executorService=Executors.newSingleThreadExecutor();
        Future<Integer> data=executorService.submit(c);
        System.out.println(data.get());
        executorService.shutdown();


//        Thread t1=new Thread(runnable);
//        t1.start();
//        Thread t2=new Thread(runnable);
//        t2.start();


//        Runnable threadDemo = new ThreadDemo();
//        Thread t1=new Thread(threadDemo);
//        t1.start();
//
//        Runnable threadDemo1 = new ThreadDemo();
//        Thread t2=new Thread(threadDemo1);
//        t2.start();

//        Runnable runnable = () -> {
//            int count = 0;
//            for (int i = 0; i < 10; i++) {
//                System.out.println("Printed " + count + " by " + Thread.currentThread().getName());
//                count++;
//            }
//        };

//        Thread thread=new Thread(()->{
//            int count=0;
//            for (int i=0;i<10;i++){
//                System.out.println("Printed "+count +" by "+Thread.currentThread().getName());
//                count++;
//            }
//        });

//        Callable<Integer> thread=()->{
//            int max=0;
//            for (int i=0;i<10;i++){
//                System.out.println("Printed "+i +" by "+Thread.currentThread().getName());
//                if(i>max){
//                    max=i;
//                }
//            }
//            return max;
//        };

//        List<Callable<Integer>> tasks= Arrays.asList(thread,thread,thread);
//        ExecutorService executorService= Executors.newFixedThreadPool(3);
//        Future<?> f=executorService.submit(()->{
//            System.out.println("hello");
//            return "Jashan";
//        });
//        f.cancel(true);
//        System.out.println(f.isCancelled());
//        System.out.println(f.get());

//        executorService.submit(thread);
//        executorService.submit(thread);
//        List<Future<Integer>> result=executorService.invokeAll(tasks);

//        List<Integer> data = result.stream().map(a -> {
//            try {
//                return a.get();
//            } catch (InterruptedException e) {
//                throw new RuntimeException(e);
//            } catch (ExecutionException e) {
//                throw new RuntimeException(e);
//            }
//        }).collect(Collectors.toList());
//        result.stream().forEach(a-> {
//            try {
//                System.out.println("Result: "+a.get());
//            } catch (InterruptedException e) {
//                throw new RuntimeException(e);
//            } catch (ExecutionException e) {
//                throw new RuntimeException(e);
//            }
//        });
//        System.out.println("Result: "+data);
//        executorService.shutdown();



    }
}
