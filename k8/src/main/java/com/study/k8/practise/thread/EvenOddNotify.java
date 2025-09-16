//package com.study.k8.practise.thread;
//
//class Printer{
//    boolean isOddInvoke=true;
//
//    boolean isEvenInvoke=false;
////    boolean isPrimeInvoke=false;
//
//    public  void printEven(int number) {
//        synchronized (this){
////            while(!isEvenInvoke) {
//            while(isOddInvoke) {
//                try {
//                    wait(); // Wait for the odd thread to notify
//                } catch (InterruptedException e) {
//                    Thread.currentThread().interrupt();
//                }
//            }
//            System.out.println("Even : "+number);
//            isOddInvoke = true; // Set the flag to indicate even number has been printed
//            notify(); // Notify the odd thread
//        }
//
//    }
//
//    public  void printOdd(int number) {
//
//        synchronized (this){
//            while (!isOddInvoke) {
//                try {
//                    wait(); // Wait for the even thread to notify
//                } catch (InterruptedException e) {
//                    Thread.currentThread().interrupt();
//                }
//            }
//            System.out.println("Odd : "+number);
//            isOddInvoke = false; // Set the flag to indicate odd number has been printed
//            notify(); // Notify the even thread
//        }
//
//    }
//
////    public  void printPrime(int number) {
////
////        synchronized (this){
////            while (!isPrimeInvoke) {
////                try {
////                    wait(); // Wait for the even thread to notify
////                } catch (InterruptedException e) {
////                    Thread.currentThread().interrupt();
////                }
////            }
////            System.out.println("Prime : "+number);
////        }
////
////    }
//
////    public void notifyCalls() {
////        synchronized (this) {
////            isOddInvoke = false; // Allow odd numbers to print
////            isPrimeInvoke = true; // Allow prime numbers to print
////            isEvenInvoke =true; //Allow even numbers to print
////            notifyAll();
////        }
////    }
//}
//
//class EvenPrinter implements Runnable{
//
//    Printer1 printer;
//
//    EvenPrinter(Printer1 printer) {
//        this.printer = printer;
//    }
//
//    @Override
//    public void run() {
//        for(int i=1;i<10;i++){
//            if(i%2==0){
//                printer.printEven(i);
//            }
//        }
////        printer.notifyCalls();
//    }
//}
//
//class OddPrinter implements Runnable {
//    Printer1 printer;
//
//    OddPrinter(Printer1 printer) {
//        this.printer = printer;
//    }
//
//    @Override
//    public void run() {
//        for (int i = 1; i < 10; i++) {
//            if (i % 2 != 0) {
//                printer.printOdd(i);
//            }
//        }
////        printer.notifyCalls();
//    }
//}
//
//
////class PrimePrinter implements Runnable {
////    Printer printer;
////
////    PrimePrinter(Printer printer) {
////        this.printer = printer;
////    }
////
////    @Override
////    public void run() {
////        for (int i = 1; i < 10; i++) {
////            if (isPrime(i)) {
////                printer.printPrime(i);
////            }
////        }
////    }
////
////    public boolean isPrime(int number) {
////        if (number <= 1) {
////            return false; // Numbers less than or equal to 1 are not prime
////        }
////        for (int i = 2; i <= Math.sqrt(number); i++) {
////            if (number % i == 0) {
////                return false; // Found a divisor, not a prime number
////            }
////        }
////        return true; // No divisors found, it's a prime number
////    }
////
////}
//
//public class EvenOddNotify {
//
//    public static void main(String[] args) {
//
//        Printer1 printer=new Printer1();
//        EvenPrinter even=new EvenPrinter(printer);
//        OddPrinter odd=new OddPrinter(printer);
////        PrimePrinter prime=new PrimePrinter(printer);
//
//        Thread evenThread=new Thread(even);
//        Thread oddThread=new Thread(odd);
////        Thread primeThread=new Thread(prime);
//
//        evenThread.start();
//        oddThread.start();
////        primeThread.start();
//
////        Runnable even=()->{
////            for(int i=1;i<10;i++){
////                if(i%2==0){
////                    System.out.println(i);
////                }
////            }
////        };
////
////        Runnable odd=()->{
////            for(int i=1;i<10;i++){
////                if(i%2!=0){
////                    System.out.println(i);
////                }
////            }
////        };
//
//
//
//    }
//
//}
