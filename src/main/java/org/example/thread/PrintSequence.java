package org.example.thread;

public class PrintSequence implements Runnable {

    private static final int PRINT_UPTO = 10;
    private static int number = 1;
    int remainder;
    private static final Object lock = new Object();

    PrintSequence(int remainder){
        this.remainder = remainder;
    }

    @Override
    public void run() {
        while (number < PRINT_UPTO){
            synchronized (lock){
                while (number % 3 != remainder){
                    try{
                        lock.wait();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
                System.out.println(Thread.currentThread().getName() + " " +number);
                number++;
                lock.notifyAll();
            }

        }
    }

    public static void main(String[] args){
        PrintSequence runnable1 = new PrintSequence(1);
        PrintSequence runnable2 = new PrintSequence(2);
        PrintSequence runnable3 = new PrintSequence(0);

        Thread t1 = new Thread(runnable1 , "t1");
        Thread t2 = new Thread(runnable2 , "t2");
        Thread t3 = new Thread(runnable3 , "t3");

        t1.start();
        t2.start();
        t3.start();
    }
}
