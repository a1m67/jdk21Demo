package org.example.jdk21demo.test.concurrent;

/**
 * 文件描述
 *
 * @author Meng
 * @version 1.0
 * @date 2025-07-30 18:08:31
 */
public class PrintABC {
    private int state = 0; // 0:A, 1:B, 2:C
    private final Object lock = new Object();

    private void print(char c, int targetState) throws InterruptedException {
        synchronized (lock) {
            for (int i = 0; i < 10; i++) {
                while (state != targetState) {
                    lock.wait();
                }
                System.out.print(c);
                state = (state + 1) % 3;  // 切换状态，保证下一个线程打印
                lock.notifyAll();
            }
        }
    }

    public static void main(String[] args) {
        PrintABC p = new PrintABC();

        Thread t1 = new Thread(() -> {
            try {
                p.print('A', 0);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        Thread t2 = new Thread(() -> {
            try {
                p.print('B', 1);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        Thread t3 = new Thread(() -> {
            try {
                p.print('C', 2);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        t1.start();
        t2.start();
        t3.start();
    }
}
