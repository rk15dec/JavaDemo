package org.example.thread;

import java.util.concurrent.ThreadLocalRandom;

public class OddEvenPrinter {

    private static final int PRINT_UPTO = 20;
    private static int number = 1;
    private static final Object lock = new Object();

    public static void main (String[] args){

        Runnable oddPrinter = () -> {
            while(true){
                synchronized (lock){
                    while (number <= PRINT_UPTO && number % 2 == 0){
                        try{
                            lock.wait();
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    }

                    if(number > PRINT_UPTO) {
                        lock.notify();
                        break;
                    }
                    System.out.println(Thread.currentThread().getName() + number++);
                    lock.notify();
                }
            }
        };

        Runnable evenPrinter = () -> {
            while (true){
                synchronized (lock){
                    while (number <= PRINT_UPTO && number % 2 ==1){
                        try {
                            lock.wait();
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    }

                    if(number > PRINT_UPTO){
                        lock.notify();
                        break;
                    }
                    System.out.println(Thread.currentThread().getName() + number++);
                    lock.notify();
                }
            }
        };

        Thread oddThread = new Thread(oddPrinter , "Odd-Thread ");
        Thread evenThread = new Thread(evenPrinter , "Even-Thread ");
        oddThread.start();
        evenThread.start();
    }

}
