package com.study.k8.practise.thread;

class Message {
    private String content;
    private boolean empty = true;

    public void write(String message) {
        synchronized (this) {
            while (!empty) {
                try {
                    wait(); // wait until message is consumed
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
            content = message;
            empty = false;
            System.out.println("Produced: " + message);
            notify(); // notify waiting thread
        }
    }

    public String read() {
        synchronized (this) {
            while (empty) {
                try {
                    wait(); // wait until message is available
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
            empty = true;
            String message = content;
            System.out.println("Consumed: " + message);
            notify(); // notify producer
            return message;
        }
    }
}

class Producer implements Runnable {
    private Message message;

    public Producer(Message message) {
        this.message = message;
    }

    public void run() {
        String[] messages = { "One", "Two", "Three", "Four", "Done" };
        for (String msg : messages) {
            message.write(msg);
            try {
                Thread.sleep(500); // simulate work
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}

class Consumer implements Runnable {
    private Message message;

    public Consumer(Message message) {
        this.message = message;
    }

    public void run() {
        for (int i = 0; i < 5; i++) {
            message.read();
            try {
                Thread.sleep(1000); // simulate work
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}

public class WaitNotifyWithSyncBlock {
    public static void main(String[] args) {
        Message message = new Message();
        Message message1=new Message();
        Thread producer = new Thread(new Producer(message));
        Thread consumer = new Thread(new Consumer(message));

        producer.start();
        consumer.start();
    }
}
