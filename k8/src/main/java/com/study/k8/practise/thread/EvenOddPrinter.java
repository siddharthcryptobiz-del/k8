package com.study.k8.practise.thread;

public class EvenOddPrinter {
    public static void main(String[] args) {
        Printer p=new Printer();
        Runnable r=()->{
            try {
                p.even();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        } ;

        Runnable r1=()->{
            try {
                p.odd();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        } ;

        Thread evenThread=new Thread(r);
        Thread oddThread=new Thread(r1);
        evenThread.start();
        oddThread.start();
    }
}

class PrinterThread extends Thread{
    @Override
    public void run() {
        super.run();
    }
}

class Printer {
    int count=0;
    int max=10;
    boolean isOdd=true;
    public synchronized void odd() throws InterruptedException {
        while(count<=max){
            if (!isOdd){
                wait();
            }
            System.out.println("Odd : "+count++);
            isOdd=false;
            notify();
        }
    }
    public synchronized void even() throws InterruptedException {

        while(count<=max){
            if (isOdd){
                wait();
            }
            System.out.println("Even : "+count++);
            isOdd=true;
            notify();
        }

    }
}
