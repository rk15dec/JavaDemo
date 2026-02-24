package org.example.thread;

class PrintABC {

    private static final Object lock = new Object();
    private static int state = 0; // 0 -> A, 1 -> B, 2 -> C
    private static final int TIMES = 3;

    static class Printer implements Runnable {
        private final char ch;
        private final int targetState;
        Printer(char ch, int targetState) {
            this.ch = ch;
            this.targetState = targetState;
        }

        @Override
        public void run() {
            for (int i = 0; i < TIMES; i++) {
                synchronized (lock) {
                    while (state % 3 != targetState) {
                        try {
                            lock.wait();
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                        }
                    }
                    System.out.print(ch);
                    state++;
                    lock.notifyAll();
                }
            }
        }
    }

    public static void main(String[] args) {
        Thread t1 = new Thread(new Printer('A', 0));
        Thread t2 = new Thread(new Printer('B', 1));
        Thread t3 = new Thread(new Printer('C', 2));

        t1.start();
        t2.start();
        t3.start();
    }
}
