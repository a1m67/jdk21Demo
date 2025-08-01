package org.example.jdk21demo.test.concurrent;

/**
 * 文件描述
 *
 * @author Meng
 * @version 1.0
 * @date 2025-07-30 18:30:05
 */
public class ADoBDoADoBDo {
    private Object lock = new Object();
    private int state = 0;
    // 修正版
    private void doSth(char c,int targetState) throws InterruptedException {
        for (int i = 0; i < 5; i++) {
            synchronized (lock) {
                while (state != targetState) {
                    lock.wait();
                }
                System.out.println(c);
                state = (state + 1) % 2;
                lock.notifyAll();
            }
        }
    }

//    private void doSth(char c,int targetState) throws InterruptedException {
//        synchronized (lock) {
//            for (int i = 0; i < 5; i++) {
//                while (state != targetState) {
//                    lock.wait();
//                }
//                System.out.println(c);
//                state= (state+1) % 2;
//                lock.notifyAll();
//            }
//        }
//    }

    public static void main(String[] args) {
        ADoBDoADoBDo aDoBDoADoBDo = new ADoBDoADoBDo();
        Thread t1 = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    aDoBDoADoBDo.doSth('A', 0);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });
        Thread t2 = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    aDoBDoADoBDo.doSth('B', 1);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });
        t1.start();
        t2.start();
    }
}
