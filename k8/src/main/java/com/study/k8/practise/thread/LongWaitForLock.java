package com.study.k8.practise.thread;

import java.util.concurrent.locks.ReentrantLock;

public class LongWaitForLock {
    private final ReentrantLock lock = new ReentrantLock();

    public void threadAWork() {
        lock.lock();
        try {
            System.out.println("Thread-A: Step 1");
            Thread.sleep(1000);

            System.out.println("Thread-A: Unlocking to allow others...");
            lock.unlock(); // Manually unlock mid-way

            Thread.sleep(100); // Simulate waiting before resuming

            System.out.println("Thread-A: Re-locking to continue...");
            lock.lock(); // Re-lock to continue

            System.out.println("Thread-A: Step 2");
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            if (lock.isHeldByCurrentThread()) {
                lock.unlock();
            }
        }
    }

    public void threadBWork() {
        lock.lock();
        try {
            System.out.println("Thread-B: Doing quick work");
        } finally {
            lock.unlock();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        LongWaitForLock obj = new LongWaitForLock();

        Thread t1 = new Thread(obj::threadAWork);
        Thread t2 = new Thread(() -> {
//            try {
//                Thread.sleep(1200); // Start after Thread-A unlocks
                obj.threadBWork();
//            } catch (InterruptedException e) {}
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();
    }
}
