package org.example.jdk21demo.test.concurrent;

/**
 * 文件描述
 *
 * @author Meng
 * @version 1.0
 * @date 2025-07-30 18:43:57
 */
public class TwoThreadTo100 {
    private int state = 0;
    private final Object lock = new Object();
    // 修正版
    private void pt(int targetState) throws InterruptedException {
        while (true) {
            synchronized (lock) {
                if (state >= 100) break;
                while (state % 2 != targetState) {
                    lock.wait();
                    if (state >= 100) return;
                }
                System.out.println(Thread.currentThread().getName() + ": " + state++);
                lock.notifyAll();
            }
        }
    }

    //    private void pt (int targetState) throws InterruptedException {
//        synchronized (lock) {
//            while (state < 100) {
//                while (state %2 != targetState) {
//                    lock.wait();
//                }
//                System.out.println(Thread.currentThread().getName() + ": " + state++);
//                lock.notifyAll();
//            }
//        }
//    }

    public static void main(String[] args) {
        TwoThreadTo100 tt = new TwoThreadTo100();
        Thread t1 = new Thread(() -> {
            try {
                tt.pt(0);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
        Thread t2 = new Thread(() -> {
            try {
                tt.pt(1);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
        t1.start();
        t2.start();
    }
}
