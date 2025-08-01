package org.example.jdk21demo.test.lock;

import java.util.concurrent.locks.ReentrantReadWriteLock;

public class ReadWriteLockExample {
    private final ReentrantReadWriteLock rwLock = new ReentrantReadWriteLock();
    private int count = 0;

    public void increment() {
        rwLock.writeLock().lock();
        try {
            count++;
        } finally {
            rwLock.writeLock().unlock();
        }
    }

    public int getCount() {
        rwLock.readLock().lock();
        try {
            return count;
        } finally {
            rwLock.readLock().unlock();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        ReadWriteLockExample example = new ReadWriteLockExample();

        Thread writer = new Thread(() -> {
            for (int i = 0; i < 1000; i++) example.increment();
        });

        Thread reader1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                System.out.println("Reader1 count: " + example.getCount());
            }
        });

        Thread reader2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                System.out.println("Reader2 count: " + example.getCount());
            }
        });

        writer.start();
        reader1.start();
        reader2.start();

        writer.join();
        reader1.join();
        reader2.join();
    }
}
