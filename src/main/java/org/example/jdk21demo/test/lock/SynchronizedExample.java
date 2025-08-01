package org.example.jdk21demo.test.lock;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class SynchronizedExample {
    private int count = 0;

    public synchronized void increment() {
        count++;
    }

    public synchronized int getCount() {
        return count;
    }

    public static void main(String[] args) throws InterruptedException {
        SynchronizedExample example = new SynchronizedExample();

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                example.increment();
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                example.increment();
            }
        });

        log.info("t1 started");
        t1.start();
        log.info("t2 started");
        t2.start();
        t1.join();
        t2.join();

        System.out.println("count = " + example.getCount());
    }
}
