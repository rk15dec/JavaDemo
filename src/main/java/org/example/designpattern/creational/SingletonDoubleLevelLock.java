package org.example.designpattern.creational;

public class SingletonDoubleLevelLock {

    private static volatile SingletonDoubleLevelLock instance;

    private SingletonDoubleLevelLock(){

    }

    public static SingletonDoubleLevelLock getInstance(){

        // First check without locking
        if(instance == null){
            synchronized (SingletonDoubleLevelLock.class){
                // Second check with locking
                if(instance == null){
                    instance = new SingletonDoubleLevelLock();
                }
            }
        }
        return instance;
    }

    public static void main(String[] args) {

        Runnable task = () -> {
            SingletonDoubleLevelLock instance = SingletonDoubleLevelLock.getInstance();
            System.out.println(Thread.currentThread().getName()
                    + " -> "
                    + instance.hashCode());
        };

        // Create multiple threads
        Thread t1 = new Thread(task, "Thread-1");
        Thread t2 = new Thread(task, "Thread-2");
        Thread t3 = new Thread(task, "Thread-3");
        Thread t4 = new Thread(task, "Thread-4");

        t1.start();
        t2.start();
        t3.start();
        t4.start();
    }
}
