package com.study.k8.practise.thread;

public class PubSubExample {
    public static void main(String[] args) {
        Print p = new Print();
        Thread t = new Publish(p);
        t.start();

        Thread t1 = new Consume(p);
        t1.start();
    }
}

class Publish extends Thread {
    Print p;

    public Publish(Print p) {
        this.p = p;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < 3; i++){
                p.produce();
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}

class Consume extends Thread {
    Print p;

    public Consume(Print p) {
        this.p = p;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < 3; i++){
                p.consumer();
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}

class Print {
    boolean queue = false;

    synchronized void produce() throws InterruptedException {
        if (queue) {
            wait();
        }

        System.out.println("Msg Produced");
        queue = true;
        notify();
    }

    synchronized void consumer() throws InterruptedException {
        if (!queue) {
            wait();
        }
        queue = false;
        notify();
        System.out.println("Msg Consumed");
    }
}