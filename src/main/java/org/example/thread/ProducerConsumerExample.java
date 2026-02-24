package org.example.thread;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class ProducerConsumerExample {
    // Shared buffer (queue) for producer and consumer
    private static final BlockingQueue<Integer> queue = new LinkedBlockingQueue<>(10);

    // Producer class that produces data and puts it into the queue
    class Producer implements Runnable {
        private final BlockingQueue<Integer> queue;

        public Producer(BlockingQueue<Integer> queue) {
            this.queue = queue;
        }

        @Override
        public void run() {
            try {
                for (int i = 0; i < 10; i++) {
                    System.out.println("Produced: " + i);
                    queue.put(i); // Blocks if the queue is full
                    Thread.sleep(500); // Simulate time taken to produce
                }
                queue.put(-1); // Sentinel value to indicate termination
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                e.printStackTrace();
            }
        }
    }

    // Consumer class that consumes data from the queue
    class Consumer implements Runnable {
        private final BlockingQueue<Integer> queue;

        public Consumer(BlockingQueue<Integer> queue) {
            this.queue = queue;
        }

        @Override
        public void run() {
            try {
                while (true) {
                    Integer value = queue.take(); // Blocks if the queue is empty
                    if (value == -1) {
                        break; // Termination signal
                    }
                    System.out.println("Consumed: " + value);
                    Thread.sleep(1000); // Simulate time taken to consume
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {

        ProducerConsumerExample example = new ProducerConsumerExample();
        // Create producer and consumer threads
        Thread producer = new Thread(example.new Producer(queue));
        Thread consumer = new Thread(example.new Consumer(queue));

        // Start threads
        producer.start();
        consumer.start();
    }
}

