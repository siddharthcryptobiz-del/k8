package com.study.k8.practise.thread;

class A extends Thread {


    public void run() {
        B b=new B();
        b.start();
        try {
            b.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        for (int i = 1; i <= 5; i++) {
            System.out.println(Thread.currentThread().getName() + " - " + i);
        }
    }

}

class B extends Thread {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(Thread.currentThread().getName() + " - " + i);
        }
    }
}

public class JoinExample {
    public static void main(String[] args) throws InterruptedException {
//        Thread thread1=new Thread(()->{
//            int count=0;
//            for (int i=0;i<10;i++){
//                System.out.println("Printed "+count +" by "+Thread.currentThread().getName());
//                count++;
//            }
//        });
//
//        Thread thread2=new Thread(()->{
//            int count=0;
//            for (int i=0;i<10;i++){
//                System.out.println("Printed "+count +" by "+Thread.currentThread().getName());
//                count++;
//            }
//        });
//
//

        A a=new A();
        a.start();
//        B b=new B();
//        b.start();
    }
}
