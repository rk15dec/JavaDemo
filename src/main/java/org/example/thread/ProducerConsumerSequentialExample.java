package org.example.thread;

import java.util.LinkedList;
import java.util.Queue;

public class ProducerConsumerSequentialExample {

    // Shared buffer between producer and consumer
    private final Queue<Integer> buffer = new LinkedList<>();
    private final int MAX_BUFFER_SIZE = 5;

    // Producer thread
    class Producer implements Runnable {
        private int value = 0;  // Starting value for producing numbers

        @Override
        public void run() {
            try {
                while (true) {
                    produce();
                    Thread.sleep((int) (Math.random() * 1000)); // Simulate time delay
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        private void produce() throws InterruptedException {
            synchronized (buffer) {
                while (buffer.size() == MAX_BUFFER_SIZE) {
                    System.out.println("Buffer is full, producer is waiting...");
                    buffer.wait(); // Wait until space is available
                }
                buffer.add(value);
                System.out.println("Produced: " + value);
                value++;  // Increment the value for the next production
                buffer.notifyAll(); // Notify consumers that a new item is available
            }
        }
    }

    // Consumer thread
    class Consumer implements Runnable {
        @Override
        public void run() {
            try {
                while (true) {
                    consume();
                    Thread.sleep((int) (Math.random() * 1000)); // Simulate time delay
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        private void consume() throws InterruptedException {
            synchronized (buffer) {
                while (buffer.isEmpty()) {
                    System.out.println("Buffer is empty, consumer is waiting...");
                    buffer.wait(); // Wait until an item is available
                }
                int item = buffer.poll();
                System.out.println("Consumed: " + item);
                buffer.notifyAll(); // Notify producers that space is available
            }
        }
    }

    public static void main(String[] args) {
        ProducerConsumerSequentialExample example = new ProducerConsumerSequentialExample();

        Thread producerThread = new Thread(example.new Producer());
        Thread consumerThread = new Thread(example.new Consumer());

        producerThread.start();
        consumerThread.start();
    }
}