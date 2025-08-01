package org.example.jdk21demo.test.lock;

/**
 * 文件描述
 *
 * @author Meng
 * @version 1.0
 * @date 2025-07-30 17:59:23
 */
public class MySynchronizedLock {
    private int count = 0;
    private synchronized int getCount() {
        return count;
    }
    private synchronized void increment() {
        count = count + 1;
        return;
    }

    public static void main(String[] args) {

    }
}
