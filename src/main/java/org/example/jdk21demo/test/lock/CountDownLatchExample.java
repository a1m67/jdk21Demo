package org.example.jdk21demo.test.lock;

import java.util.concurrent.CountDownLatch;

public class CountDownLatchExample {
    private static final int THREADS = 3;
    private static CountDownLatch latch = new CountDownLatch(THREADS);

    public static void main(String[] args) throws InterruptedException {
        for (int i = 0; i < THREADS; i++) {
            new Thread(() -> {
                System.out.println(Thread.currentThread().getName() + " done work");
                latch.countDown();
            }).start();
        }

        latch.await();  // 等待所有线程完成
        System.out.println("All threads finished.");
    }
}
