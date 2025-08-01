package org.example.jdk21demo.test.lock;

import java.util.concurrent.locks.LockSupport;

public class LockSupportExample {
    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
            System.out.println("Thread t1 parking...");
            LockSupport.park();
            System.out.println("Thread t1 unparked!");
        });

        t1.start();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {}

        System.out.println("Main thread calling unpark...");
        LockSupport.unpark(t1);
    }
}
