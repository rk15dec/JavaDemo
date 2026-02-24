package org.example.thread;

class PrintNumberLetterSequence {

    private static final Object lock = new Object();
    private static boolean numberTurn = true;
    private static int number = 1;
    private static char letter = 'A';
    private static final int N = 5; // change as needed

    static class NumberPrinter implements Runnable {
        @Override
        public void run() {
            while (number <= N) {
                synchronized (lock) {
                    while (!numberTurn) {
                        try {
                            lock.wait();
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                        }
                    }
                    System.out.print(number + " ");
                    number++;
                    numberTurn = false;
                    lock.notifyAll();
                }
            }
        }
    }

    static class LetterPrinter implements Runnable {
        @Override
        public void run() {
            while (letter < 'A' + N) {
                synchronized (lock) {
                    while (numberTurn) {
                        try {
                            lock.wait();
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                        }
                    }
                    System.out.print(letter + " ");
                    letter++;
                    numberTurn = true;
                    lock.notifyAll();
                }
            }
        }
    }

    public static void main(String[] args) {
        Thread t1 = new Thread(new NumberPrinter(), "Number-Thread");
        Thread t2 = new Thread(new LetterPrinter(), "Letter-Thread");

        t1.start();
        t2.start();
    }
}

