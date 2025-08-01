package org.example.jdk21demo.test.concurrent;

/**
 * 文件描述
 *
 * @author Meng
 * @version 1.0
 * @date 2025-07-30 18:55:54
 */
//public class Print12A34B {
//    private Object lock = new Object();
//    private int count = 0;
//    int A_COUNT = 1;
//    char B_COUNT = 'A';
//    private int state = 0;
//    private void print(int count, int targetState) {
//        synchronized (lock) {
//            while (A_COUNT <= 52) {
//
//            for (int i = 0; i < count; i++) {
//                while (state != targetState) {
//                    try {
//                        lock.wait();
//                    } catch (InterruptedException e) {
//                        Thread.currentThread().interrupt();
//                    }
//                }
//                if (state % 2 ==0) {
//                    System.out.println(Thread.currentThread().getName() + ":" + A_COUNT++);
//                } else {
//                    System.out.println(Thread.currentThread().getName() + ":" + B_COUNT++);
//                }
//            }
//                state = (state + 1) % 2; // 切换状态
//                lock.notifyAll();
//            }
//        }
//    }
//
//    public static void main(String[] args) {
//        Print12A34B p = new Print12A34B();
//        Thread t1 = new Thread(new Runnable() {
//            @Override
//            public void run() {
//                p.print(2,0);
//            }
//        });
//        Thread t2 = new Thread(new Runnable() {
//            @Override
//            public void run() {
//                p.print(1,1);
//            }
//        });
//        t1.start();
//        t2.start();
//    }
//}

// 修正版
public class Print12A34B {
    private final Object lock = new Object();
    private int num = 1; // 1~52
    private char letter = 'A'; // A~Z
    private boolean numberTurn = true; // true: 打印数字，false: 打印字母

    public void printNumber() {
        for (int i = 0; i < 26; i++) {
            synchronized (lock) {
                while (!numberTurn) {
                    try {
                        lock.wait();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
                // 打印两个数字
                System.out.print(num++);
                System.out.print(num++);
                numberTurn = false;
                lock.notifyAll();
            }
        }
    }

    public void printLetter() {
        for (int i = 0; i < 26; i++) {
            synchronized (lock) {
                while (numberTurn) {
                    try {
                        lock.wait();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
                // 打印一个字母
                System.out.print(letter++);
                numberTurn = true;
                lock.notifyAll();
            }
        }
    }

    public static void main(String[] args) {
        Print12A34B obj = new Print12A34B();
        new Thread(obj::printNumber).start();
        new Thread(obj::printLetter).start();
    }
}
